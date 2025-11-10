'use client';

import { Alert } from 'react-bootstrap';
import { ApiError } from '@/lib/error-handler';

interface ErrorAlertProps {
  error: ApiError | null;
  onDismiss?: () => void;
}

export default function ErrorAlert({ error, onDismiss }: ErrorAlertProps) {
  if (!error) {
    return null;
  }

  return (
    <Alert variant="danger" dismissible onClose={onDismiss}>
      <Alert.Heading>Error {error.status}</Alert.Heading>
      <p>{error.message}</p>
      {error.errors && (
        <ul className="mb-0">
          {Object.entries(error.errors).map(([field, message]) => (
            <li key={field}>
              <strong>{field}:</strong> {message}
            </li>
          ))}
        </ul>
      )}
    </Alert>
  );
}

