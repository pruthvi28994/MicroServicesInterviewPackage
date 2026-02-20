import { Component, computed, OnInit, signal } from '@angular/core';
import { Store } from '@ngrx/store';
import { AppState } from '../../store/ngrx.state';
import { decrementCounter, incrementCounter, resetCounter } from '../../store/ngrx.actions';
import { selectCounterState } from '../../store/ngrx.selectors';
import { AsyncPipe, CommonModule } from '@angular/common';
import { map, Observable, of, single } from 'rxjs';
import { HighlightDirective } from '../../directives/highlight.directive';

@Component({
  selector: 'app-ngrx-demo',
  standalone: true,
  imports: [AsyncPipe, CommonModule,HighlightDirective],
  templateUrl: './ngrx-demo.component.html',
  styleUrl: './ngrx-demo.component.scss'
})
export class NgrxDemoComponent implements OnInit {
  counter$: any
  cartItems: any = signal([
    { id: 1, name: 'Product A', price: 10, quantity: signal(2) },
    { id: 2, name: 'Product B', price: 20, quantity: signal(1) }
  ]);
  subtotal:any;
  tax :any
  total:any

  constructor(private store: Store<AppState>) {
    this.counter$ = this.store.select(selectCounterState);
  }
  ngOnInit(): void {
    this.subtotal = computed(() =>
      this.cartItems().reduce((acc: number, item: { price: number; quantity: () => number; }) => acc + item.price * item.quantity(), 0)
    );

    this.tax = computed(() => this.calculateTax(this.subtotal()));
    this.total = computed(() => this.calculateTotal(this.subtotal(), this.tax()));
  }
  

  incrementCounter(): void {
    this.store.dispatch(incrementCounter());
  }

  decrementCounter(): void {
    this.store.dispatch(decrementCounter());
  }

  resetCounter(): void {
    this.store.dispatch(resetCounter());
  }


  decreaseQuantity(item: any): void {
    item.quantity.update((q: number) => Math.max(0, q - 1));
    console.log('Decreased quantity for', item.name, 'to', item.quantity());
  }
  increaseQuantity(item: any): void {
    item.quantity.update((q: number) => q + 1);
    console.log('Increased quantity for', item.name, 'to', item.quantity());
  }

  calculateTax(subtotal: number): number {
    console.log('Calculating tax for subtotal:', subtotal);
    return subtotal * 0.2; // Assuming a tax rate of 20%
  }

  calculateTotal(subtotal: number, tax: number): number {
    return subtotal + tax;
  }
}