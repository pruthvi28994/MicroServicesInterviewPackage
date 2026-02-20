import { AuthUser } from "../models/auth.user.model";

export interface AppState {
    user: AuthUser | null;  ///Store the authenticated user information, including token and other relevant details
    loggedIn: boolean; ///Indicates whether the user is currently logged in or not. This can be used to control access to certain parts of the application and to display different UI elements based on the user's authentication status.
    loading: boolean;
    error: any | null;
    counter: number;
}


export const initialAuthState: AppState = {
    user: null,
    loading: false,
    error: null,
    loggedIn: false,
    counter: 0
};