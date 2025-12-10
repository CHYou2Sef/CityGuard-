'use client';

import { useState } from 'react';
import type { IncidentType, IncidentStatus, Governorate, Priority } from '@/lib/types/incident';

interface IncidentFiltersProps {
    onFilterChange: (filters: FilterValues) => void;
    loading?: boolean;
}

export interface FilterValues {
    type?: IncidentType;
    status?: IncidentStatus;
    governorate?: Governorate;
    priority?: Priority;
    city?: string;
}


const incidentTypes = [
    'POTHOLE', 'STREET_LIGHTING', 'WATER_LEAK', 'SEWAGE_ISSUE', 'FIRE',
    'ACCIDENT', 'VANDALISM', 'ILLEGAL_DUMPING', 'POLLUTION', 'TREE_FALLEN',
    'FLOOD', 'GARBAGE_COLLECTION', 'STRAY_ANIMALS', 'NOISE_COMPLAINT'
] as const;

const statuses = ['REPORTED', 'IN_PROGRESS', 'RESOLVED', 'CLOSED', 'REJECTED'] as const;

const priorities = ['URGENT', 'HIGH', 'MEDIUM', 'LOW'] as const;

const governorates = [
    'TUNIS', 'ARIANA', 'BEN_AROUS', 'MANOUBA', 'NABEUL', 'ZAGHOUAN', 'BIZERTE',
    'BEJA', 'JENDOUBA', 'KEF', 'SILIANA', 'KAIROUAN', 'KASSERINE', 'SIDI_BOUZID',
    'SOUSSE', 'MONASTIR', 'MAHDIA', 'SFAX', 'GABES', 'MEDENINE', 'TATAOUINE',
    'GAFSA', 'TOZEUR', 'KEBILI'
] as const;


export default function IncidentFilters({ onFilterChange, loading }: IncidentFiltersProps) {
    const [filters, setFilters] = useState<FilterValues>({});

    const handleChange = (key: keyof FilterValues, value: string) => {
        const newFilters = {
            ...filters,
            [key]: value || undefined,
        };
        setFilters(newFilters);
        onFilterChange(newFilters);
    };

    const handleClear = () => {
        setFilters({});
        onFilterChange({});
    };

    const hasActiveFilters = Object.values(filters).some(v => v !== undefined && v !== '');

    return (
        <div className="bg-white dark:bg-gray-800 rounded-lg shadow-lg p-6 mb-6">
            <div className="flex items-center justify-between mb-4">
                <h3 className="text-lg font-semibold text-gray-900 dark:text-gray-100">Filters</h3>
                {hasActiveFilters && (
                    <button
                        onClick={handleClear}
                        disabled={loading}
                        className="text-sm text-blue-600 hover:text-blue-800 dark:text-blue-400 dark:hover:text-blue-300 font-medium transition-colors disabled:opacity-50"
                    >
                        Clear All
                    </button>
                )}
            </div>

            <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-5 gap-4">
                {/* Type Filter */}
                <div>
                    <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                        Type
                    </label>
                    <select
                        value={filters.type || ''}
                        onChange={(e) => handleChange('type', e.target.value)}
                        disabled={loading}
                        className="w-full px-3 py-2 border border-gray-300 dark:border-gray-600 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent bg-white dark:bg-gray-700 text-gray-900 dark:text-gray-100 disabled:opacity-50"
                    >
                        <option value="">All Types</option>
                        {incidentTypes.map((type) => (
                            <option key={type} value={type}>
                                {type.replace(/_/g, ' ')}
                            </option>
                        ))}
                    </select>
                </div>

                {/* Status Filter */}
                <div>
                    <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                        Status
                    </label>
                    <select
                        value={filters.status || ''}
                        onChange={(e) => handleChange('status', e.target.value)}
                        disabled={loading}
                        className="w-full px-3 py-2 border border-gray-300 dark:border-gray-600 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent bg-white dark:bg-gray-700 text-gray-900 dark:text-gray-100 disabled:opacity-50"
                    >
                        <option value="">All Statuses</option>
                        {statuses.map((status) => (
                            <option key={status} value={status}>
                                {status}
                            </option>
                        ))}
                    </select>
                </div>

                {/* Priority Filter */}
                <div>
                    <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                        Priority
                    </label>
                    <select
                        value={filters.priority || ''}
                        onChange={(e) => handleChange('priority', e.target.value)}
                        disabled={loading}
                        className="w-full px-3 py-2 border border-gray-300 dark:border-gray-600 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent bg-white dark:bg-gray-700 text-gray-900 dark:text-gray-100 disabled:opacity-50"
                    >
                        <option value="">All Priorities</option>
                        {priorities.map((priority) => (
                            <option key={priority} value={priority}>
                                {priority}
                            </option>
                        ))}
                    </select>
                </div>

                {/* Governorate Filter */}
                <div>
                    <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                        Governorate
                    </label>
                    <select
                        value={filters.governorate || ''}
                        onChange={(e) => handleChange('governorate', e.target.value)}
                        disabled={loading}
                        className="w-full px-3 py-2 border border-gray-300 dark:border-gray-600 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent bg-white dark:bg-gray-700 text-gray-900 dark:text-gray-100 disabled:opacity-50"
                    >
                        <option value="">All Governorates</option>
                        {governorates.map((gov) => (
                            <option key={gov} value={gov}>
                                {gov.replace(/_/g, ' ')}
                            </option>
                        ))}
                    </select>
                </div>

                {/* City Filter */}
                <div>
                    <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                        City
                    </label>
                    <input
                        type="text"
                        value={filters.city || ''}
                        onChange={(e) => handleChange('city', e.target.value)}
                        disabled={loading}
                        placeholder="Enter city name"
                        className="w-full px-3 py-2 border border-gray-300 dark:border-gray-600 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent bg-white dark:bg-gray-700 text-gray-900 dark:text-gray-100 placeholder-gray-400 dark:placeholder-gray-500 disabled:opacity-50"
                    />
                </div>
            </div>
        </div>
    );
}
