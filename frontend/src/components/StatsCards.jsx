import React from 'react';
import { ListTodo, Clock, CheckCircle2, AlertCircle, Layers } from 'lucide-react';

export const StatsCards = ({ stats, activeFilter, onSelectFilter }) => {
  const cards = [
    {
      id: 'ALL',
      title: 'Total Tasks',
      count: stats.total || 0,
      icon: Layers,
      color: 'blue',
      bgClass: 'stat-blue',
    },
    {
      id: 'TODO',
      title: 'To Do',
      count: stats.todo || 0,
      icon: ListTodo,
      color: 'slate',
      bgClass: 'stat-slate',
    },
    {
      id: 'IN_PROGRESS',
      title: 'In Progress',
      count: stats.inProgress || 0,
      icon: Clock,
      color: 'amber',
      bgClass: 'stat-amber',
    },
    {
      id: 'COMPLETED',
      title: 'Completed',
      count: stats.completed || 0,
      icon: CheckCircle2,
      color: 'emerald',
      bgClass: 'stat-emerald',
    },
    {
      id: 'HIGH_PRIORITY',
      title: 'High Priority',
      count: stats.highPriority || 0,
      icon: AlertCircle,
      color: 'rose',
      bgClass: 'stat-rose',
    },
  ];

  return (
    <div className="stats-grid">
      {cards.map((card) => {
        const Icon = card.icon;
        const isActive = activeFilter === card.id;

        return (
          <div
            key={card.id}
            className={`stat-card ${card.bgClass} ${isActive ? 'active' : ''}`}
            onClick={() => onSelectFilter(card.id)}
            role="button"
            tabIndex={0}
          >
            <div className="stat-header">
              <span className="stat-title">{card.title}</span>
              <div className="stat-icon-wrapper">
                <Icon size={18} />
              </div>
            </div>
            <div className="stat-count">{card.count}</div>
          </div>
        );
      })}
    </div>
  );
};
