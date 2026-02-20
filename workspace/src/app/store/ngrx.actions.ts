import { createAction, props } from "@ngrx/store";
import { AuthUser } from "../models/auth.user.model";

// Authentication actions
export const login = createAction('[Auth] Login', props<{ username: string; password: string }>());
export const loginSuccess = createAction('[Auth] Login Success', props<{ user: AuthUser }>());
export const loginFailure = createAction('[Auth] Login Failure', props<{ error: any }>());
export const logout = createAction('[Auth] Logout');
export const setUser = createAction('[Auth] Set User', props<{ user: AuthUser | null }>());

// Counter actions
export const incrementCounter = createAction('[Counter] Increment');
export const decrementCounter = createAction('[Counter] Decrement');
export const resetCounter = createAction('[Counter] Reset');