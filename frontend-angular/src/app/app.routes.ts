import { Routes } from '@angular/router';
import { Home } from './home/home';
import { GroupList } from './group-list/group-list';
import { GroupEdit } from './group-edit/group-edit';

export const routes: Routes = [
  { path: '', redirectTo: '/home', pathMatch: 'full' },
  {
    path: 'home',
    component: Home
  },
  {
    path: 'groups',
    component: GroupList
  },
   {
    path: 'group/:id',
    component: GroupEdit
  }
];