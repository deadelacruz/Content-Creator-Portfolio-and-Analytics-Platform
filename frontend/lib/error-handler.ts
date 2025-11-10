import axios, { AxiosError } from 'axios';

export interface ApiError {
  status: number;
  message: string;
  timestamp?: string;
  errors?: Record<string, string>;
}

export function handleApiError(error: unknown): ApiError {
  if (axios.isAxiosError(error)) {
    const axiosError = error as AxiosError<ApiError>;
    if (axiosError.response) {
      // Server responded with error status
      return {
        status: axiosError.response.status,
        message: axiosError.response.data?.message || 'An error occurred',
        timestamp: axiosError.response.data?.timestamp,
        errors: axiosError.response.data?.errors,
      };
    } else if (axiosError.request) {
      // Request was made but no response received
      const baseUrl = axiosError.config?.baseURL || 'unknown';
      const url = axiosError.config?.url || 'unknown';
      const code = axiosError.code as string | undefined;
      const message = code === 'ECONNREFUSED' 
        ? `Unable to connect to the server at ${baseUrl}. Make sure the backend server is running on port 8080.`
        : code === 'ETIMEDOUT'
        ? `Connection to ${baseUrl} timed out. The server may be slow or unresponsive.`
        : `Unable to connect to the server at ${baseUrl}${url ? `/${url}` : ''}. Please check your connection and ensure the backend is running.`;
      
      console.error('Connection error details:', {
        code,
        baseURL: baseUrl,
        url,
        message: axiosError.message,
        stack: axiosError.stack
      });
      
      return {
        status: 0,
        message,
      };
    }
  }
  
  // Unknown error
  return {
    status: 500,
    message: 'An unexpected error occurred',
  };
}

export function getErrorMessage(error: unknown): string {
  const apiError = handleApiError(error);
  return apiError.message;
}

