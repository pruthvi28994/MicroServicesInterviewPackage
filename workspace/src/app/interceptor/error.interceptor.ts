import { HttpInterceptorFn } from '@angular/common/http';

export const errorInterceptor: HttpInterceptorFn = (req, next) => {
  // Add your error handling logic here, e.g., catch errors and display a notification
  return next(req);
};
