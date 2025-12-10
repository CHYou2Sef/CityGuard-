// REST API service for incident management

import { apiFetch, REST_API_URL } from './client';
import type {
    Incident,
    IncidentRequest,
    StatusUpdateRequest,
    PageResponse,
    IncidentType,
    IncidentStatus,
    Governorate,
    Priority,
} from '../types/incident';

const INCIDENTS_URL = `${REST_API_URL}/api/incidents`;

export interface GetIncidentsParams {
    type?: IncidentType;
    status?: IncidentStatus;
    governorate?: Governorate;
    city?: string;
    priority?: Priority;
    page?: number;
    size?: number;
    sort?: string;
}

export const incidentApi = {
    /**
     * Get all incidents with optional filters and pagination
     */
    async getIncidents(params: GetIncidentsParams = {}): Promise<PageResponse<Incident>> {
        return apiFetch<PageResponse<Incident>>(INCIDENTS_URL, {
            params: params as Record<string, string | number | boolean | undefined>,
        });
    },

    /**
     * Get incident by ID
     */
    async getIncidentById(id: number): Promise<Incident> {
        return apiFetch<Incident>(`${INCIDENTS_URL}/${id}`);
    },

    /**
     * Create a new incident
     */
    async createIncident(request: IncidentRequest): Promise<Incident> {
        return apiFetch<Incident>(INCIDENTS_URL, {
            method: 'POST',
            body: JSON.stringify(request),
        });
    },

    /**
     * Update incident status
     */
    async updateStatus(id: number, request: StatusUpdateRequest): Promise<Incident> {
        return apiFetch<Incident>(`${INCIDENTS_URL}/${id}/status`, {
            method: 'PUT',
            body: JSON.stringify(request),
        });
    },

    /**
     * Delete incident
     */
    async deleteIncident(id: number): Promise<void> {
        return apiFetch<void>(`${INCIDENTS_URL}/${id}`, {
            method: 'DELETE',
        });
    },

    /**
     * Get statistics
     */
    async getStatistics(): Promise<Record<string, unknown>> {
        return apiFetch<Record<string, unknown>>(`${INCIDENTS_URL}/stats`);
    },
};
