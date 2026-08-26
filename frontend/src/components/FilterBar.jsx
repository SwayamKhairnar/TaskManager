import React from 'react';
import { Search, Plus, SlidersHorizontal, ArrowUpDown } from 'lucide-react';

export const FilterBar = ({
  search,
  onSearchChange,
  status,
  onStatusChange,
  priority,
  onPriorityChange,
  sort,
  onSortChange,
  onOpenCreateModal,
}) => {
  return (
    <div className="filter-bar">
      <div className="search-box">
        <Search size={18} className="search-icon" />
        <input
          type="text"
          placeholder="Search tasks by title or description..."
          value={search}
          onChange={(e) => onSearchChange(e.target.value)}
          className="search-input"
        />
        {search && (
          <button className="clear-search-btn" onClick={() => onSearchChange('')}>
            &times;
          </button>
        )}
      </div>

      <div className="filter-controls">
        <div className="select-wrapper">
          <SlidersHorizontal size={15} className="control-icon" />
          <select
            value={status}
            onChange={(e) => onStatusChange(e.target.value)}
            className="filter-select"
            aria-label="Filter by Status"
          >
            <option value="ALL">All Statuses</option>
            <option value="TODO">To Do</option>
            <option value="IN_PROGRESS">In Progress</option>
            <option value="COMPLETED">Completed</option>
          </select>
        </div>

        <div className="select-wrapper">
          <select
            value={priority}
            onChange={(e) => onPriorityChange(e.target.value)}
            className="filter-select"
            aria-label="Filter by Priority"
          >
            <option value="ALL">All Priorities</option>
            <option value="LOW">Low Priority</option>
            <option value="MEDIUM">Medium Priority</option>
            <option value="HIGH">High Priority</option>
          </select>
        </div>

        <div className="select-wrapper">
          <ArrowUpDown size={15} className="control-icon" />
          <select
            value={sort}
            onChange={(e) => onSortChange(e.target.value)}
            className="filter-select"
            aria-label="Sort by"
          >
            <option value="createdAt,desc">Newest First</option>
            <option value="createdAt,asc">Oldest First</option>
            <option value="dueDate,asc">Due Date (Earliest)</option>
            <option value="dueDate,desc">Due Date (Latest)</option>
            <option value="title,asc">Title (A-Z)</option>
          </select>
        </div>

        <button className="btn-primary" onClick={onOpenCreateModal}>
          <Plus size={18} />
          <span>New Task</span>
        </button>
      </div>
    </div>
  );
};
