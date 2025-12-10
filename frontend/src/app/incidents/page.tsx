'use client';

import { useEffect, useState } from 'react';
import { useRouter } from 'next/navigation';
import Link from 'next/link';
import IncidentTable from '@/components/IncidentTable';
import IncidentFilters, { type FilterValues } from '@/components/IncidentFilters';
import { incidentApi } from '@/lib/api/rest';
import type { Incident, PageResponse } from '@/lib/types/incident';

export default function IncidentsPage() {
    const router = useRouter();
    const [incidents, setIncidents] = useState<Incident[]>([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState<string | null>(null);
    const [page, setPage] = useState(0);
    const [totalPages, setTotalPages] = useState(0);
    const [filters, setFilters] = useState<FilterValues>({});

    const fetchIncidents = async (currentPage: number, currentFilters: FilterValues) => {
        try {
            setLoading(true);
            setError(null);
            const response: PageResponse<Incident> = await incidentApi.getIncidents({
                ...currentFilters,
                page: currentPage,
                size: 20,
            });
            setIncidents(response.content);
            setTotalPages(response.totalPages);
        } catch (err) {
            setError(err instanceof Error ? err.message : 'Failed to load incidents');
            console.error('Error fetching incidents:', err);
        } finally {
            setLoading(false);
        }
    };

    useEffect(() => {
        fetchIncidents(page, filters);
    }, [page, filters]);

    const handleFilterChange = (newFilters: FilterValues) => {
        setFilters(newFilters);
        setPage(0); // Reset to first page when filters change
    };

    const handleView = (id: number) => {
        router.push(`/incidents/${id}`);
    };

    const handleDelete = async (id: number) => {
        if (!confirm('Are you sure you want to delete this incident?')) {
            return;
        }

        try {
            await incidentApi.deleteIncident(id);
            // Refresh the list
            fetchIncidents(page, filters);
        } catch (err) {
            alert(err instanceof Error ? err.message : 'Failed to delete incident');
        }
    };

    return (
        <div className="min-h-screen bg-gradient-to-br from-gray-50 to-gray-100 dark:from-gray-900 dark:to-black">
            {/* Header */}
            <header className="bg-white dark:bg-gray-800 shadow-md">
                <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-6">
                    <div className="flex items-center justify-between">
                        <div>
                            <Link href="/" className="text-blue-600 hover:text-blue-800 dark:text-blue-400 dark:hover:text-blue-300 text-sm font-medium mb-2 inline-block">
                                ← Back to Dashboard
                            </Link>
                            <h1 className="text-3xl font-bold text-gray-900 dark:text-white">
                                All Incidents
                            </h1>
                            <p className="text-gray-600 dark:text-gray-400 mt-1">
                                Browse, filter, and manage incident reports
                            </p>
                        </div>
                        <Link
                            href="/incidents/new"
                            className="px-6 py-3 bg-blue-600 hover:bg-blue-700 text-white font-semibold rounded-lg shadow-lg transition-all transform hover:scale-105"
                        >
                            + New Incident
                        </Link>
                    </div>
                </div>
            </header>

            {/* Main Content */}
            <main className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
                {error && (
                    <div className="bg-red-50 dark:bg-red-900 border-l-4 border-red-500 p-4 mb-6 rounded-lg">
                        <div className="flex items-center">
                            <svg className="w-6 h-6 text-red-500 mr-3" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M12 8v4m0 4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
                            </svg>
                            <div>
                                <h3 className="text-red-800 dark:text-red-200 font-semibold">Error Loading Incidents</h3>
                                <p className="text-red-700 dark:text-red-300 text-sm mt-1">{error}</p>
                            </div>
                        </div>
                    </div>
                )}

                <IncidentFilters onFilterChange={handleFilterChange} loading={loading} />

                <IncidentTable
                    incidents={incidents}
                    onView={handleView}
                    onDelete={handleDelete}
                    loading={loading}
                />

                {/* Pagination */}
                {totalPages > 1 && (
                    <div className="mt-6 flex items-center justify-between bg-white dark:bg-gray-800 px-6 py-4 rounded-lg shadow-lg">
                        <div className="text-sm text-gray-700 dark:text-gray-300">
                            Page {page + 1} of {totalPages}
                        </div>
                        <div className="flex gap-2">
                            <button
                                onClick={() => setPage(Math.max(0, page - 1))}
                                disabled={page === 0 || loading}
                                className="px-4 py-2 bg-gray-200 dark:bg-gray-700 text-gray-700 dark:text-gray-300 rounded-lg hover:bg-gray-300 dark:hover:bg-gray-600 disabled:opacity-50 disabled:cursor-not-allowed transition-colors"
                            >
                                Previous
                            </button>
                            <button
                                onClick={() => setPage(Math.min(totalPages - 1, page + 1))}
                                disabled={page >= totalPages - 1 || loading}
                                className="px-4 py-2 bg-blue-600 text-white rounded-lg hover:bg-blue-700 disabled:opacity-50 disabled:cursor-not-allowed transition-colors"
                            >
                                Next
                            </button>
                        </div>
                    </div>
                )}
            </main>
        </div>
    );
}
