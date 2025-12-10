// Type definitions matching backend DTOs

export enum IncidentType {
    POTHOLE = 'POTHOLE',
    STREET_LIGHTING = 'STREET_LIGHTING',
    WATER_LEAK = 'WATER_LEAK',
    SEWAGE_ISSUE = 'SEWAGE_ISSUE',
    FIRE = 'FIRE',
    ACCIDENT = 'ACCIDENT',
    VANDALISM = 'VANDALISM',
    ILLEGAL_DUMPING = 'ILLEGAL_DUMPING',
    POLLUTION = 'POLLUTION',
    TREE_FALLEN = 'TREE_FALLEN',
    FLOOD = 'FLOOD',
    GARBAGE_COLLECTION = 'GARBAGE_COLLECTION',
    STRAY_ANIMALS = 'STRAY_ANIMALS',
    NOISE_COMPLAINT = 'NOISE_COMPLAINT',
}

export enum IncidentStatus {
    REPORTED = 'REPORTED',
    IN_PROGRESS = 'IN_PROGRESS',
    RESOLVED = 'RESOLVED',
    CLOSED = 'CLOSED',
    REJECTED = 'REJECTED',
}

export enum Priority {
    URGENT = 'URGENT',
    HIGH = 'HIGH',
    MEDIUM = 'MEDIUM',
    LOW = 'LOW',
}

export enum Governorate {
    TUNIS = 'TUNIS',
    ARIANA = 'ARIANA',
    BEN_AROUS = 'BEN_AROUS',
    MANOUBA = 'MANOUBA',
    NABEUL = 'NABEUL',
    ZAGHOUAN = 'ZAGHOUAN',
    BIZERTE = 'BIZERTE',
    BEJA = 'BEJA',
    JENDOUBA = 'JENDOUBA',
    KEF = 'KEF',
    SILIANA = 'SILIANA',
    KAIROUAN = 'KAIROUAN',
    KASSERINE = 'KASSERINE',
    SIDI_BOUZID = 'SIDI_BOUZID',
    SOUSSE = 'SOUSSE',
    MONASTIR = 'MONASTIR',
    MAHDIA = 'MAHDIA',
    SFAX = 'SFAX',
    GABES = 'GABES',
    MEDENINE = 'MEDENINE',
    TATAOUINE = 'TATAOUINE',
    GAFSA = 'GAFSA',
    TOZEUR = 'TOZEUR',
    KEBILI = 'KEBILI',
}

export interface Location {
    latitude: number;
    longitude: number;
    address?: string;
    governorate?: Governorate;
    city?: string;
    district?: string;
}

export interface Reporter {
    name?: string;
    phone?: string;
    email?: string;
}

export interface Incident {
    id: number;
    type: IncidentType;
    description: string;
    location: Location;
    status: IncidentStatus;
    priority: Priority;
    reporter?: Reporter;
    createdAt: string;
    updatedAt: string;
    resolvedAt?: string;
}

export interface IncidentRequest {
    type: IncidentType;
    description: string;
    latitude: number;
    longitude: number;
    address?: string;
    governorate?: Governorate;
    city?: string;
    district?: string;
    reporterName?: string;
    reporterPhone?: string;
    reporterEmail?: string;
}

export interface StatusUpdateRequest {
    status: IncidentStatus;
    notes?: string;
}

export interface PageResponse<T> {
    content: T[];
    totalElements: number;
    totalPages: number;
    size: number;
    number: number;
    first: boolean;
    last: boolean;
}

export interface DashboardStats {
    totalIncidents: number;
    urgentIncidents: number;
    incidentsByStatus: StatusCount[];
    incidentsByGovernorate: GovernorateCount[];
    incidentsByType: TypeCount[];
    recentIncidents: Incident[];
}

export interface StatusCount {
    status: IncidentStatus;
    count: number;
}

export interface GovernorateCount {
    governorate: Governorate;
    count: number;
}

export interface TypeCount {
    type: IncidentType;
    count: number;
}

// Helper functions
export const getIncidentTypeLabel = (type: IncidentType): string => {
    return type.replace(/_/g, ' ').toLowerCase().replace(/\b\w/g, l => l.toUpperCase());
};

export const getStatusColor = (status: IncidentStatus): string => {
    switch (status) {
        case IncidentStatus.REPORTED:
            return 'bg-blue-100 text-blue-800 dark:bg-blue-900 dark:text-blue-200';
        case IncidentStatus.IN_PROGRESS:
            return 'bg-yellow-100 text-yellow-800 dark:bg-yellow-900 dark:text-yellow-200';
        case IncidentStatus.RESOLVED:
            return 'bg-green-100 text-green-800 dark:bg-green-900 dark:text-green-200';
        case IncidentStatus.CLOSED:
            return 'bg-gray-100 text-gray-800 dark:bg-gray-900 dark:text-gray-200';
        case IncidentStatus.REJECTED:
            return 'bg-red-100 text-red-800 dark:bg-red-900 dark:text-red-200';
        default:
            return 'bg-gray-100 text-gray-800';
    }
};

export const getPriorityColor = (priority: Priority): string => {
    switch (priority) {
        case Priority.URGENT:
            return 'bg-red-100 text-red-800 dark:bg-red-900 dark:text-red-200';
        case Priority.HIGH:
            return 'bg-orange-100 text-orange-800 dark:bg-orange-900 dark:text-orange-200';
        case Priority.MEDIUM:
            return 'bg-yellow-100 text-yellow-800 dark:bg-yellow-900 dark:text-yellow-200';
        case Priority.LOW:
            return 'bg-green-100 text-green-800 dark:bg-green-900 dark:text-green-200';
        default:
            return 'bg-gray-100 text-gray-800';
    }
};
