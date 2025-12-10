'use client';

import type { DashboardStats } from '@/lib/types/incident';
import { getStatusColor, getPriorityColor, getIncidentTypeLabel } from '@/lib/types/incident';

interface DashboardStatsProps {
    stats: DashboardStats;
    loading?: boolean;
}

export default function DashboardStatsComponent({ stats, loading }: DashboardStatsProps) {
    if (loading) {
        return (
            <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6 mb-8">
                {[...Array(4)].map((_, i) => (
                    <div key={i} className="animate-pulse bg-gray-200 dark:bg-gray-700 rounded-lg h-32"></div>
                ))}
            </div>
        );
    }

    return (
        <div className="space-y-8">
            {/* Summary Cards */}
            <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
                <div className="bg-gradient-to-br from-blue-500 to-blue-600 rounded-lg shadow-lg p-6 text-white">
                    <div className="flex items-center justify-between">
                        <div>
                            <p className="text-blue-100 text-sm font-medium">Total Incidents</p>
                            <p className="text-3xl font-bold mt-2">{stats.totalIncidents}</p>
                        </div>
                        <div className="bg-blue-400 bg-opacity-30 rounded-full p-3">
                            <svg className="w-8 h-8" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M9 12h6m-6 4h6m2 5H7a2 2 0 01-2-2V5a2 2 0 012-2h5.586a1 1 0 01.707.293l5.414 5.414a1 1 0 01.293.707V19a2 2 0 01-2 2z" />
                            </svg>
                        </div>
                    </div>
                </div>

                <div className="bg-gradient-to-br from-red-500 to-red-600 rounded-lg shadow-lg p-6 text-white">
                    <div className="flex items-center justify-between">
                        <div>
                            <p className="text-red-100 text-sm font-medium">Urgent Incidents</p>
                            <p className="text-3xl font-bold mt-2">{stats.urgentIncidents}</p>
                        </div>
                        <div className="bg-red-400 bg-opacity-30 rounded-full p-3">
                            <svg className="w-8 h-8" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-3L13.732 4c-.77-1.333-2.694-1.333-3.464 0L3.34 16c-.77 1.333.192 3 1.732 3z" />
                            </svg>
                        </div>
                    </div>
                </div>

                <div className="bg-gradient-to-br from-green-500 to-green-600 rounded-lg shadow-lg p-6 text-white">
                    <div className="flex items-center justify-between">
                        <div>
                            <p className="text-green-100 text-sm font-medium">Resolved</p>
                            <p className="text-3xl font-bold mt-2">
                                {stats.incidentsByStatus.find(s => s.status === 'RESOLVED')?.count || 0}
                            </p>
                        </div>
                        <div className="bg-green-400 bg-opacity-30 rounded-full p-3">
                            <svg className="w-8 h-8" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z" />
                            </svg>
                        </div>
                    </div>
                </div>

                <div className="bg-gradient-to-br from-yellow-500 to-yellow-600 rounded-lg shadow-lg p-6 text-white">
                    <div className="flex items-center justify-between">
                        <div>
                            <p className="text-yellow-100 text-sm font-medium">In Progress</p>
                            <p className="text-3xl font-bold mt-2">
                                {stats.incidentsByStatus.find(s => s.status === 'IN_PROGRESS')?.count || 0}
                            </p>
                        </div>
                        <div className="bg-yellow-400 bg-opacity-30 rounded-full p-3">
                            <svg className="w-8 h-8" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M13 10V3L4 14h7v7l9-11h-7z" />
                            </svg>
                        </div>
                    </div>
                </div>
            </div>

            {/* Charts Section */}
            <div className="grid grid-cols-1 lg:grid-cols-2 gap-6">
                {/* Incidents by Status */}
                <div className="bg-white dark:bg-gray-800 rounded-lg shadow-lg p-6">
                    <h3 className="text-lg font-semibold text-gray-900 dark:text-gray-100 mb-4">Incidents by Status</h3>
                    <div className="space-y-3">
                        {stats.incidentsByStatus.map((item) => (
                            <div key={item.status}>
                                <div className="flex justify-between items-center mb-1">
                                    <span className={`text-sm font-medium px-2 py-1 rounded ${getStatusColor(item.status)}`}>
                                        {item.status}
                                    </span>
                                    <span className="text-sm font-semibold text-gray-700 dark:text-gray-300">{item.count}</span>
                                </div>
                                <div className="w-full bg-gray-200 dark:bg-gray-700 rounded-full h-2">
                                    <div
                                        className="bg-blue-500 h-2 rounded-full transition-all"
                                        style={{ width: `${(item.count / stats.totalIncidents) * 100}%` }}
                                    ></div>
                                </div>
                            </div>
                        ))}
                    </div>
                </div>

                {/* Incidents by Type */}
                <div className="bg-white dark:bg-gray-800 rounded-lg shadow-lg p-6">
                    <h3 className="text-lg font-semibold text-gray-900 dark:text-gray-100 mb-4">Incidents by Type</h3>
                    <div className="space-y-3">
                        {stats.incidentsByType.slice(0, 5).map((item) => (
                            <div key={item.type}>
                                <div className="flex justify-between items-center mb-1">
                                    <span className="text-sm font-medium text-gray-700 dark:text-gray-300">
                                        {getIncidentTypeLabel(item.type)}
                                    </span>
                                    <span className="text-sm font-semibold text-gray-700 dark:text-gray-300">{item.count}</span>
                                </div>
                                <div className="w-full bg-gray-200 dark:bg-gray-700 rounded-full h-2">
                                    <div
                                        className="bg-purple-500 h-2 rounded-full transition-all"
                                        style={{ width: `${(item.count / stats.totalIncidents) * 100}%` }}
                                    ></div>
                                </div>
                            </div>
                        ))}
                    </div>
                </div>
            </div>

            {/* Recent Incidents */}
            <div className="bg-white dark:bg-gray-800 rounded-lg shadow-lg p-6">
                <h3 className="text-lg font-semibold text-gray-900 dark:text-gray-100 mb-4">Recent Incidents</h3>
                <div className="space-y-3">
                    {stats.recentIncidents.slice(0, 5).map((incident) => (
                        <div key={incident.id} className="flex items-center justify-between p-3 bg-gray-50 dark:bg-gray-700 rounded-lg hover:bg-gray-100 dark:hover:bg-gray-600 transition-colors">
                            <div className="flex-1">
                                <div className="flex items-center gap-2">
                                    <span className="font-medium text-gray-900 dark:text-gray-100">#{incident.id}</span>
                                    <span className="text-sm text-gray-600 dark:text-gray-400">{getIncidentTypeLabel(incident.type)}</span>
                                </div>
                                <p className="text-sm text-gray-700 dark:text-gray-300 mt-1 truncate">{incident.description}</p>
                            </div>
                            <div className="flex items-center gap-2 ml-4">
                                <span className={`px-2 py-1 text-xs font-semibold rounded-full ${getStatusColor(incident.status)}`}>
                                    {incident.status}
                                </span>
                                <span className={`px-2 py-1 text-xs font-semibold rounded-full ${getPriorityColor(incident.priority)}`}>
                                    {incident.priority}
                                </span>
                            </div>
                        </div>
                    ))}
                </div>
            </div>
        </div>
    );
}
