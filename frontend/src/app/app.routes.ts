import { Routes } from '@angular/router';

export const routes: Routes = [
    {path: '', component: SetListComponent},
    {path: 'sets/new', component: SetCreateComponent},
    {path: 'sets/:id', component: SetDetailComponent},
    {path: 'sets/:id/flashcards', component: FlashcardComponent},
    {path: 'sets/:id/test', component: TestComponent},
    {path: '**', redirectTo: ''},
];
