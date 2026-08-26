import React, { useState, useEffect, useCallback } from 'react';
import { useAuth } from '../context/AuthContext';
import { Navbar } from '../components/Navbar';
import { StatsCards } from '../components/StatsCards';
import { FilterBar } from '../components/FilterBar';
import { TaskList } from '../components/TaskList';
import { TaskModal } from '../components/TaskModal';
import { DeleteModal } from '../components/DeleteModal';
import { taskService } from '../services/api';
import { CheckCircle2, AlertCircle } from 'lucide-react';

export const DashboardPage = () => {
  const { user } = useAuth();

  const [tasks, setTasks] = useState([]);
  const [stats, setStats] = useState({ total: 0, todo: 0, inProgress: 0, completed: 0, highPriority: 0 });
  const [loading, setLoading] = useState(true);

  // Filters and Pagination
  const [search, setSearch] = useState('');
  const [status, setStatus] = useState('ALL');
  const [priority, setPriority] = useState('ALL');
  const [sort, setSort] = useState('createdAt,desc');
  const [page, setPage] = useState(0);
  const [totalPages, setTotalPages] = useState(0);
  const [totalElements, setTotalElements] = useState(0);

  // Modals state
  const [isTaskModalOpen, setIsTaskModalOpen] = useState(false);
  const [editingTask, setEditingTask] = useState(null);
  const [isDeleteModalOpen, setIsDeleteModalOpen] = useState(false);
  const [deletingTask, setDeletingTask] = useState(null);

  // Notifications / Toast
  const [notification, setNotification] = useState(null);

  const showNotification = (message, type = 'success') => {
    setNotification({ message, type });
    setTimeout(() => {
      setNotification(null);
    }, 4000);
  };

  const fetchStats = useCallback(async () => {
    try {
      const statsData = await taskService.getStats();
      if (statsData) {
        setStats(statsData);
      }
    } catch (err) {
      console.error('Failed to load stats:', err);
    }
  }, []);

  const fetchTasks = useCallback(async () => {
    try {
      setLoading(true);
      const data = await taskService.getTasks({
        page,
        size: 9,
        status,
        priority,
        search,
        sort,
      });

      if (data) {
        setTasks(data.content || []);
        setTotalPages(data.totalPages || 0);
        setTotalElements(data.totalElements || 0);
      }
    } catch (err) {
      console.error('Failed to load tasks:', err);
      showNotification(err.message || 'Failed to load tasks', 'error');
    } finally {
      setLoading(false);
    }
  }, [page, status, priority, search, sort]);

  useEffect(() => {
    fetchTasks();
    fetchStats();
  }, [fetchTasks, fetchStats]);

  // Quick stat card click filter
  const handleSelectStatFilter = (filterId) => {
    setPage(0);
    if (filterId === 'ALL') {
      setStatus('ALL');
      setPriority('ALL');
    } else if (filterId === 'HIGH_PRIORITY') {
      setStatus('ALL');
      setPriority('HIGH');
    } else {
      setStatus(filterId);
      setPriority('ALL');
    }
  };

  const handleOpenCreateModal = () => {
    setEditingTask(null);
    setIsTaskModalOpen(true);
  };

  const handleOpenEditModal = (task) => {
    setEditingTask(task);
    setIsTaskModalOpen(true);
  };

  const handleOpenDeleteModal = (task) => {
    setDeletingTask(task);
    setIsDeleteModalOpen(true);
  };

  const handleSaveTask = async (taskData) => {
    if (editingTask) {
      await taskService.updateTask(editingTask.id, taskData);
      showNotification('Task updated successfully!');
    } else {
      await taskService.createTask(taskData);
      showNotification('Task created successfully!');
    }
    fetchTasks();
    fetchStats();
  };

  const handleDeleteTask = async () => {
    if (deletingTask) {
      await taskService.deleteTask(deletingTask.id);
      showNotification('Task deleted successfully!');
      fetchTasks();
      fetchStats();
    }
  };

  const handleStatusToggle = async (task) => {
    try {
      const nextStatus = task.status === 'COMPLETED' ? 'TODO' : 'COMPLETED';
      await taskService.updateTask(task.id, {
        title: task.title,
        description: task.description,
        status: nextStatus,
        priority: task.priority,
        dueDate: task.dueDate,
      });
      showNotification(
        nextStatus === 'COMPLETED' ? 'Task marked as completed!' : 'Task marked as to do!'
      );
      fetchTasks();
      fetchStats();
    } catch (err) {
      showNotification(err.message || 'Failed to update task status', 'error');
    }
  };

  return (
    <div className="app-container">
      <Navbar />

      <main className="main-content">
        <div className="content-container">
          {notification && (
            <div className={`toast-notification toast-${notification.type}`}>
              {notification.type === 'success' ? (
                <CheckCircle2 size={18} />
              ) : (
                <AlertCircle size={18} />
              )}
              <span>{notification.message}</span>
            </div>
          )}

          <div className="welcome-banner">
            <div className="welcome-text">
              <h1>Welcome back, {user?.userName}!</h1>
              <p>Here is an overview of your active tasks and priorities.</p>
            </div>
          </div>

          <StatsCards
            stats={stats}
            activeFilter={
              priority === 'HIGH' && status === 'ALL'
                ? 'HIGH_PRIORITY'
                : status
            }
            onSelectFilter={handleSelectStatFilter}
          />

          <FilterBar
            search={search}
            onSearchChange={(val) => {
              setSearch(val);
              setPage(0);
            }}
            status={status}
            onStatusChange={(val) => {
              setStatus(val);
              setPage(0);
            }}
            priority={priority}
            onPriorityChange={(val) => {
              setPriority(val);
              setPage(0);
            }}
            sort={sort}
            onSortChange={(val) => {
              setSort(val);
              setPage(0);
            }}
            onOpenCreateModal={handleOpenCreateModal}
          />

          <TaskList
            tasks={tasks}
            loading={loading}
            page={page}
            totalPages={totalPages}
            totalElements={totalElements}
            onPageChange={setPage}
            onEdit={handleOpenEditModal}
            onDelete={handleOpenDeleteModal}
            onStatusToggle={handleStatusToggle}
            onOpenCreateModal={handleOpenCreateModal}
          />
        </div>
      </main>

      <TaskModal
        isOpen={isTaskModalOpen}
        onClose={() => setIsTaskModalOpen(false)}
        onSave={handleSaveTask}
        task={editingTask}
      />

      <DeleteModal
        isOpen={isDeleteModalOpen}
        onClose={() => setIsDeleteModalOpen(false)}
        onConfirm={handleDeleteTask}
        taskTitle={deletingTask?.title || ''}
      />
    </div>
  );
};
