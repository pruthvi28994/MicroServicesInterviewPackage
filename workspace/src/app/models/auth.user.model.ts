export interface LoginResponse {
  status: string;
  message: string;
  timeStamp: string; // ISO string
  userInfo: BackendUser;
  token: string;
}

export interface BackendUser {
  id: number;
  userName: string;
  firstName?: string; // optional, can be added if needed
  lastName?: string;  // optional, can be added if needed
  password?: string; // hashed on server — do NOT store this on client/state
  roles?: string;    // e.g. "ADMIN,STAFF"
}

/**
 * AuthUser is the shape you should keep in the client/store.
 * Excludes sensitive fields and converts roles to an array.
 */
export interface AuthUser {
  id: number;
  firstName?: string; // optional, can be added if needed
  lastName?: string;  // optional, can be added if needed
  userName: string;
  roles: string[];   // parsed from BackendUser.roles
  token?: string;    // token attached when storing after login
}

export function mapLoginResponseToAuthUser(resp: LoginResponse): AuthUser {
  const backend = resp.userInfo;
  return {
    id: backend.id,
    firstName: backend.firstName,
    lastName: backend.lastName,
    userName: backend.userName,
    roles: (backend.roles ?? '').split(',').map(r => r.trim()).filter(Boolean),
    token: resp.token
  };
}