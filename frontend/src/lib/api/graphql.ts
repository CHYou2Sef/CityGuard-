// GraphQL API service for dashboard queries

import { apiFetch, GRAPHQL_API_URL } from './client';
import type {
    DashboardStats,
    Incident,
    IncidentType,
    IncidentStatus,
    Priority,
    Governorate,
    IncidentRequest,
} from '../types/incident';

interface GraphQLResponse<T> {
    data?: T;
    errors?: Array<{ message: string }>;
}

async function graphqlQuery<T>(query: string, variables?: Record<string, unknown>): Promise<T> {
    const response = await apiFetch<GraphQLResponse<T>>(GRAPHQL_API_URL, {
        method: 'POST',
        body: JSON.stringify({ query, variables }),
    });

    if (response.errors && response.errors.length > 0) {
        throw new Error(response.errors[0].message);
    }

    if (!response.data) {
        throw new Error('No data returned from GraphQL query');
    }

    return response.data;
}

export const graphqlApi = {
    /**
     * Get dashboard statistics
     */
    async getDashboardStats(): Promise<DashboardStats> {
        const query = `
      query {
        dashboardStats {
          totalIncidents
          urgentIncidents
          incidentsByStatus {
            status
            count
          }
          incidentsByGovernorate {
            governorate
            count
          }
          incidentsByType {
            type
            count
          }
          recentIncidents {
            id
            type
            description
            status
            priority
            location {
              latitude
              longitude
              address
              governorate
              city
              district
            }
            reporter {
              name
              phone
              email
            }
            timestamps {
              createdAt
              updatedAt
              resolvedAt
            }
          }
        }
      }
    `;

        const result = await graphqlQuery<{ dashboardStats: DashboardStats }>(query);
        return result.dashboardStats;
    },

    /**
     * Get incidents with filters
     */
    async getIncidents(params: {
        governorate?: Governorate;
        city?: string;
        type?: IncidentType;
        status?: IncidentStatus;
        priority?: Priority;
        limit?: number;
    } = {}): Promise<Incident[]> {
        const query = `
      query GetIncidents(
        $governorate: Governorate
        $city: String
        $type: IncidentType
        $status: IncidentStatus
        $priority: Priority
        $limit: Int
      ) {
        incidents(
          governorate: $governorate
          city: $city
          type: $type
          status: $status
          priority: $priority
          limit: $limit
        ) {
          id
          type
          description
          status
          priority
          location {
            latitude
            longitude
            address
            governorate
            city
            district
          }
          reporter {
            name
            phone
            email
          }
          timestamps {
            createdAt
            updatedAt
            resolvedAt
          }
        }
      }
    `;

        const result = await graphqlQuery<{ incidents: Incident[] }>(query, params);
        return result.incidents;
    },

    /**
     * Get urgent incidents
     */
    async getUrgentIncidents(): Promise<Incident[]> {
        const query = `
      query {
        urgentIncidents {
          id
          type
          description
          status
          priority
          location {
            latitude
            longitude
            address
            governorate
            city
          }
          timestamps {
            createdAt
            updatedAt
          }
        }
      }
    `;

        const result = await graphqlQuery<{ urgentIncidents: Incident[] }>(query);
        return result.urgentIncidents;
    },

    /**
     * Get recent incidents
     */
    async getRecentIncidents(hours: number = 24): Promise<Incident[]> {
        const query = `
      query GetRecentIncidents($hours: Int) {
        recentIncidents(hours: $hours) {
          id
          type
          description
          status
          priority
          location {
            latitude
            longitude
            address
            governorate
            city
          }
          timestamps {
            createdAt
            updatedAt
          }
        }
      }
    `;

        const result = await graphqlQuery<{ recentIncidents: Incident[] }>(query, { hours });
        return result.recentIncidents;
    },

    /**
     * Create incident via GraphQL
     */
    async createIncident(input: IncidentRequest): Promise<Incident> {
        const mutation = `
      mutation CreateIncident($input: IncidentInput!) {
        createIncident(input: $input) {
          id
          type
          description
          status
          priority
          location {
            latitude
            longitude
            address
            governorate
            city
            district
          }
          reporter {
            name
            phone
            email
          }
          timestamps {
            createdAt
            updatedAt
          }
        }
      }
    `;

        const result = await graphqlQuery<{ createIncident: Incident }>(mutation, { input });
        return result.createIncident;
    },

    /**
     * Update incident status via GraphQL
     */
    async updateIncidentStatus(id: string, status: IncidentStatus): Promise<Incident> {
        const mutation = `
      mutation UpdateIncidentStatus($id: ID!, $status: IncidentStatus!) {
        updateIncidentStatus(id: $id, status: $status) {
          id
          type
          description
          status
          priority
          location {
            latitude
            longitude
            address
            governorate
            city
          }
          timestamps {
            createdAt
            updatedAt
            resolvedAt
          }
        }
      }
    `;

        const result = await graphqlQuery<{ updateIncidentStatus: Incident }>(mutation, { id, status });
        return result.updateIncidentStatus;
    },
};
