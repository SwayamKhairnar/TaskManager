import React from 'react';
import { Calendar, Edit3, Trash2, CheckCircle, Circle, Clock } from 'lucide-react';

export const TaskCard = ({ task, onEdit, onDelete, onStatusToggle }) => {
  const getStatusBadge = (status) => {
    switch (status) {
      case 'COMPLETED':
        return <span className="badge badge-completed">Completed</span>;
      case 'IN_PROGRESS':
        return <span className="badge badge-in-progress">In Progress</span>;
      case 'TODO':
      case 'PENDING':
      default:
        return <span className="badge badge-todo">To Do</span>;
    }
  };

  const getPriorityBadge = (priority) => {
    switch (priority) {
      case 'HIGH':
        return <span className="badge badge-high">High</span>;
      case 'MEDIUM':
        return <span className="badge badge-medium">Medium</span>;
      case 'LOW':
      default:
        return <span className="badge badge-low">Low</span>;
    }
  };

  const isDone = task.status === 'COMPLETED';

  return (
    <div className={`task-card ${isDone ? 'task-done' : ''}`}>
      <div className="task-header">
        <button
          className="task-toggle-btn"
          onClick={() => onStatusToggle(task)}
          title={isDone ? 'Mark as Incomplete' : 'Mark as Completed'}
        >
          {isDone ? (
            <CheckCircle className="check-icon done" size={20} />
          ) : (
            <Circle className="check-icon todo" size={20} />
          )}
        </button>
        <div className="task-title-group">
          <h3 className={`task-title ${isDone ? 'strikethrough' : ''}`}>{task.title}</h3>
          <div className="task-meta-badges">
            {getStatusBadge(task.status)}
            {getPriorityBadge(task.priority)}
          </div>
        </div>
      </div>

      {task.description && (
        <p className="task-description">{task.description}</p>
      )}

      <div className="task-footer">
        <div className="task-dates">
          {task.dueDate && (
            <div className="task-due-date" title="Due Date">
              <Calendar size={14} />
              <span>Due: {task.dueDate}</span>
            </div>
          )}
        </div>

        <div className="task-actions">
          <button
            className="btn-icon btn-edit"
            onClick={() => onEdit(task)}
            title="Edit Task"
          >
            <Edit3 size={16} />
          </button>
          <button
            className="btn-icon btn-delete"
            onClick={() => onDelete(task)}
            title="Delete Task"
          >
            <Trash2 size={16} />
          </button>
        </div>
      </div>
    </div>
  );
};
