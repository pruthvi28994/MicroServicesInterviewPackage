import { HttpInterceptorFn } from '@angular/common/http';

export const authInterceptor: HttpInterceptorFn = (req, next) => {
  // Add your authentication logic here, e.g., attach a token to the request headers
  const token = localStorage.getItem('authToken'); // Replace with your token retrieval logic
  if (token && !req.url.includes('/v1/login') && !req.url.includes('/v1/register-user')) { // Avoid adding token to login and registration requests
    req = req.clone({
      setHeaders: {
        Authorization: `Bearer ${token}`,
        applicationId: 'PRUTHVI_APP',
        accept: 'application/json',
      }
    });
  }
  return next(req);
};
