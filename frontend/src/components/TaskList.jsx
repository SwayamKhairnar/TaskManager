import React from 'react';
import { TaskCard } from './TaskCard';
import { ChevronLeft, ChevronRight, Inbox, Plus } from 'lucide-react';

export const TaskList = ({
  tasks,
  loading,
  page,
  totalPages,
  totalElements,
  onPageChange,
  onEdit,
  onDelete,
  onStatusToggle,
  onOpenCreateModal,
}) => {
  if (loading) {
    return (
      <div className="task-loading-container">
        <div className="spinner"></div>
        <p>Loading your tasks...</p>
      </div>
    );
  }

  if (!tasks || tasks.length === 0) {
    return (
      <div className="empty-state-card">
        <div className="empty-icon-wrapper">
          <Inbox size={48} />
        </div>
        <h3>No tasks found</h3>
        <p>You have no tasks matching the selected filters or search query.</p>
        <button className="btn-primary" onClick={onOpenCreateModal}>
          <Plus size={16} />
          <span>Create New Task</span>
        </button>
      </div>
    );
  }

  return (
    <div className="task-list-section">
      <div className="task-list-header">
        <span className="task-count-summary">
          Showing {tasks.length} of {totalElements} tasks
        </span>
      </div>

      <div className="task-grid">
        {tasks.map((task) => (
          <TaskCard
            key={task.id}
            task={task}
            onEdit={onEdit}
            onDelete={onDelete}
            onStatusToggle={onStatusToggle}
          />
        ))}
      </div>

      {totalPages > 1 && (
        <div className="pagination-bar">
          <button
            className="pagination-btn"
            disabled={page === 0}
            onClick={() => onPageChange(page - 1)}
          >
            <ChevronLeft size={16} />
            <span>Previous</span>
          </button>

          <span className="pagination-info">
            Page {page + 1} of {totalPages}
          </span>

          <button
            className="pagination-btn"
            disabled={page >= totalPages - 1}
            onClick={() => onPageChange(page + 1)}
          >
            <span>Next</span>
            <ChevronRight size={16} />
          </button>
        </div>
      )}
    </div>
  );
};
