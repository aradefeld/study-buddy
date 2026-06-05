import { bootstrapApplication } from '@angular/platform-browser';
import { appConfig } from './app/core/api/app.config';
import { App } from './app/app';

bootstrapApplication(App, appConfig)
  .catch((err) => console.error(err));
