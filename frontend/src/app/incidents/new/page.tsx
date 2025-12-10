'use client';

import { useState } from 'react';
import { useRouter } from 'next/navigation';
import Link from 'next/link';
import { incidentApi } from '@/lib/api/rest';
import type { IncidentRequest, IncidentType, Governorate } from '@/lib/types/incident';

export default function NewIncidentPage() {
    const router = useRouter();
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState<string | null>(null);
    const [formData, setFormData] = useState<IncidentRequest>({
        type: 'POTHOLE' as IncidentType,
        description: '',
        latitude: 0,
        longitude: 0,
        address: '',
        governorate: undefined,
        city: '',
        district: '',
        reporterName: '',
        reporterPhone: '',
        reporterEmail: '',
    });

    const handleSubmit = async (e: React.FormEvent) => {
        e.preventDefault();

        try {
            setLoading(true);
            setError(null);
            await incidentApi.createIncident(formData);
            router.push('/incidents');
        } catch (err) {
            setError(err instanceof Error ? err.message : 'Failed to create incident');
            console.error('Error creating incident:', err);
        } finally {
            setLoading(false);
        }
    };

    const handleChange = (field: keyof IncidentRequest, value: string | number) => {
        setFormData(prev => ({ ...prev, [field]: value }));
    };

    return (
        <div className="min-h-screen bg-gradient-to-br from-gray-50 to-gray-100 dark:from-gray-900 dark:to-black">
            {/* Header */}
            <header className="bg-white dark:bg-gray-800 shadow-md">
                <div className="max-w-4xl mx-auto px-4 sm:px-6 lg:px-8 py-6">
                    <Link href="/incidents" className="text-blue-600 hover:text-blue-800 dark:text-blue-400 dark:hover:text-blue-300 text-sm font-medium mb-2 inline-block">
                        ← Back to Incidents
                    </Link>
                    <h1 className="text-3xl font-bold text-gray-900 dark:text-white">
                        Report New Incident
                    </h1>
                    <p className="text-gray-600 dark:text-gray-400 mt-1">
                        Fill in the details below to report a new incident
                    </p>
                </div>
            </header>

            {/* Main Content */}
            <main className="max-w-4xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
                {error && (
                    <div className="bg-red-50 dark:bg-red-900 border-l-4 border-red-500 p-4 mb-6 rounded-lg">
                        <div className="flex items-center">
                            <svg className="w-6 h-6 text-red-500 mr-3" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M12 8v4m0 4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
                            </svg>
                            <div>
                                <h3 className="text-red-800 dark:text-red-200 font-semibold">Error Creating Incident</h3>
                                <p className="text-red-700 dark:text-red-300 text-sm mt-1">{error}</p>
                            </div>
                        </div>
                    </div>
                )}

                <form onSubmit={handleSubmit} className="bg-white dark:bg-gray-800 rounded-lg shadow-lg p-8">
                    {/* Incident Details */}
                    <div className="mb-8">
                        <h2 className="text-xl font-semibold text-gray-900 dark:text-gray-100 mb-4">Incident Details</h2>

                        <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
                            <div className="md:col-span-2">
                                <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                                    Type <span className="text-red-500">*</span>
                                </label>
                                <select
                                    required
                                    value={formData.type}
                                    onChange={(e) => handleChange('type', e.target.value)}
                                    className="w-full px-3 py-2 border border-gray-300 dark:border-gray-600 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent bg-white dark:bg-gray-700 text-gray-900 dark:text-gray-100"
                                >
                                    <option value="POTHOLE">Pothole</option>
                                    <option value="STREET_LIGHTING">Street Lighting</option>
                                    <option value="WATER_LEAK">Water Leak</option>
                                    <option value="SEWAGE_ISSUE">Sewage Issue</option>
                                    <option value="FIRE">Fire</option>
                                    <option value="ACCIDENT">Accident</option>
                                    <option value="VANDALISM">Vandalism</option>
                                    <option value="ILLEGAL_DUMPING">Illegal Dumping</option>
                                    <option value="POLLUTION">Pollution</option>
                                    <option value="TREE_FALLEN">Tree Fallen</option>
                                    <option value="FLOOD">Flood</option>
                                    <option value="GARBAGE_COLLECTION">Garbage Collection</option>
                                    <option value="STRAY_ANIMALS">Stray Animals</option>
                                    <option value="NOISE_COMPLAINT">Noise Complaint</option>
                                </select>
                            </div>

                            <div className="md:col-span-2">
                                <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                                    Description <span className="text-red-500">*</span>
                                </label>
                                <textarea
                                    required
                                    rows={4}
                                    value={formData.description}
                                    onChange={(e) => handleChange('description', e.target.value)}
                                    placeholder="Describe the incident in detail..."
                                    className="w-full px-3 py-2 border border-gray-300 dark:border-gray-600 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent bg-white dark:bg-gray-700 text-gray-900 dark:text-gray-100 placeholder-gray-400 dark:placeholder-gray-500"
                                />
                            </div>
                        </div>
                    </div>

                    {/* Location */}
                    <div className="mb-8">
                        <h2 className="text-xl font-semibold text-gray-900 dark:text-gray-100 mb-4">Location</h2>

                        <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
                            <div>
                                <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                                    Latitude <span className="text-red-500">*</span>
                                </label>
                                <input
                                    type="number"
                                    step="any"
                                    required
                                    value={formData.latitude}
                                    onChange={(e) => handleChange('latitude', parseFloat(e.target.value))}
                                    placeholder="36.8065"
                                    className="w-full px-3 py-2 border border-gray-300 dark:border-gray-600 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent bg-white dark:bg-gray-700 text-gray-900 dark:text-gray-100 placeholder-gray-400 dark:placeholder-gray-500"
                                />
                            </div>

                            <div>
                                <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                                    Longitude <span className="text-red-500">*</span>
                                </label>
                                <input
                                    type="number"
                                    step="any"
                                    required
                                    value={formData.longitude}
                                    onChange={(e) => handleChange('longitude', parseFloat(e.target.value))}
                                    placeholder="10.1815"
                                    className="w-full px-3 py-2 border border-gray-300 dark:border-gray-600 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent bg-white dark:bg-gray-700 text-gray-900 dark:text-gray-100 placeholder-gray-400 dark:placeholder-gray-500"
                                />
                            </div>

                            <div className="md:col-span-2">
                                <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                                    Address
                                </label>
                                <input
                                    type="text"
                                    value={formData.address}
                                    onChange={(e) => handleChange('address', e.target.value)}
                                    placeholder="Street address"
                                    className="w-full px-3 py-2 border border-gray-300 dark:border-gray-600 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent bg-white dark:bg-gray-700 text-gray-900 dark:text-gray-100 placeholder-gray-400 dark:placeholder-gray-500"
                                />
                            </div>

                            <div>
                                <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                                    Governorate
                                </label>
                                <select
                                    value={formData.governorate || ''}
                                    onChange={(e) => handleChange('governorate', e.target.value)}
                                    className="w-full px-3 py-2 border border-gray-300 dark:border-gray-600 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent bg-white dark:bg-gray-700 text-gray-900 dark:text-gray-100"
                                >
                                    <option value="">Select Governorate</option>
                                    <option value="TUNIS">Tunis</option>
                                    <option value="ARIANA">Ariana</option>
                                    <option value="BEN_AROUS">Ben Arous</option>
                                    <option value="MANOUBA">Manouba</option>
                                    <option value="NABEUL">Nabeul</option>
                                    <option value="SFAX">Sfax</option>
                                    {/* Add more governorates as needed */}
                                </select>
                            </div>

                            <div>
                                <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                                    City
                                </label>
                                <input
                                    type="text"
                                    value={formData.city}
                                    onChange={(e) => handleChange('city', e.target.value)}
                                    placeholder="City name"
                                    className="w-full px-3 py-2 border border-gray-300 dark:border-gray-600 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent bg-white dark:bg-gray-700 text-gray-900 dark:text-gray-100 placeholder-gray-400 dark:placeholder-gray-500"
                                />
                            </div>
                        </div>
                    </div>

                    {/* Reporter Information */}
                    <div className="mb-8">
                        <h2 className="text-xl font-semibold text-gray-900 dark:text-gray-100 mb-4">Reporter Information (Optional)</h2>

                        <div className="grid grid-cols-1 md:grid-cols-3 gap-6">
                            <div>
                                <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                                    Name
                                </label>
                                <input
                                    type="text"
                                    value={formData.reporterName}
                                    onChange={(e) => handleChange('reporterName', e.target.value)}
                                    placeholder="Your name"
                                    className="w-full px-3 py-2 border border-gray-300 dark:border-gray-600 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent bg-white dark:bg-gray-700 text-gray-900 dark:text-gray-100 placeholder-gray-400 dark:placeholder-gray-500"
                                />
                            </div>

                            <div>
                                <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                                    Phone
                                </label>
                                <input
                                    type="tel"
                                    value={formData.reporterPhone}
                                    onChange={(e) => handleChange('reporterPhone', e.target.value)}
                                    placeholder="+216 XX XXX XXX"
                                    className="w-full px-3 py-2 border border-gray-300 dark:border-gray-600 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent bg-white dark:bg-gray-700 text-gray-900 dark:text-gray-100 placeholder-gray-400 dark:placeholder-gray-500"
                                />
                            </div>

                            <div>
                                <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                                    Email
                                </label>
                                <input
                                    type="email"
                                    value={formData.reporterEmail}
                                    onChange={(e) => handleChange('reporterEmail', e.target.value)}
                                    placeholder="your@email.com"
                                    className="w-full px-3 py-2 border border-gray-300 dark:border-gray-600 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent bg-white dark:bg-gray-700 text-gray-900 dark:text-gray-100 placeholder-gray-400 dark:placeholder-gray-500"
                                />
                            </div>
                        </div>
                    </div>

                    {/* Submit Button */}
                    <div className="flex gap-4">
                        <button
                            type="submit"
                            disabled={loading}
                            className="flex-1 px-6 py-3 bg-blue-600 hover:bg-blue-700 text-white font-semibold rounded-lg shadow-lg transition-all disabled:opacity-50 disabled:cursor-not-allowed"
                        >
                            {loading ? 'Creating...' : 'Create Incident'}
                        </button>
                        <Link
                            href="/incidents"
                            className="px-6 py-3 bg-gray-200 dark:bg-gray-700 text-gray-700 dark:text-gray-300 font-semibold rounded-lg hover:bg-gray-300 dark:hover:bg-gray-600 transition-colors text-center"
                        >
                            Cancel
                        </Link>
                    </div>
                </form>
            </main>
        </div>
    );
}
