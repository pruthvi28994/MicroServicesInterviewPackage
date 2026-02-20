import { Component, OnInit } from '@angular/core';
import { UserDataServiceService } from '../service/user-data-service.service';
import { AsyncSubject, BehaviorSubject, defer, delay, filter, interval, map, Observable, of, ReplaySubject, Subject, take } from 'rxjs';
import { Stream } from 'stream';
import { AsyncPipe } from '@angular/common';

@Component({
  selector: 'app-rxjs-demo',
  standalone: true,
  imports: [AsyncPipe],
  templateUrl: './rxjs-demo.component.html',
  styleUrl: './rxjs-demo.component.scss'
})
export class RxjsDemoComponent implements OnInit {

  numberSubscriptions: any[] = [];
  numberSubscriptionsDelay: any[] = [];
  countryList$: Observable<string[]>;

  // Different Types of Subjects in RxJS
  subject = new Subject<number>();
  behaviorSubject = new BehaviorSubject<number>(10); // Initial value 10
  replaySubject = new ReplaySubject<number>(2); // Buffer size of 2
  asyncSubject = new AsyncSubject<number>();
  replaySubjectResult: number[] = [];
  asyncSubjectResult: number[] = [];
  behaviorSubjectResult: number[] = [];
  subjectResult: number[] = [];

  constructor(private userDataService: UserDataServiceService) {
    this.countryList$ = of(["INDIA", "US", "CANADA", "GERMANY"]);
  }

  ngOnInit(): void {

    this.subscribeToAsyncOperation();

    this.performSubjectDemo();
    this.performBehaviorSubjectDemo();
    this.performReplaySubjectDemo();
    this.performAsyncSubjectDemo();
  }

  subscribeToAsyncOperation() {
    //Take will limit the number of emissions to 5
    this.getAsyncOperationData().pipe(take(5)).subscribe({
      next: (value) => {
        this.numberSubscriptions.push(value);
        console.log('Async operation value:', value)
      }
    });

    //use delay operator to simulate network delay
    this.getAsyncOperationData().pipe(
      delay(2000),
      take(5)
    ).subscribe({
      next: (value) => {
        this.numberSubscriptionsDelay.push(value);
        console.log('Async operation value with delay:', value)
      }
    });
  }

  getAsyncOperationData(): Observable<number> {
    return interval(1000).pipe(
      map(() => Math.random())
    );
  }

  getUserData() {
    this.userDataService.getUserData().subscribe(data => {
      console.log(data);
    });
  }

  performSubjectDemo() {
     // Subject
    this.subject.next(1); // lost value, no subscribers yet
    this.subject.subscribe(value => {
      console.log('Subject Subscriber 1:', value);
      this.subjectResult.push(value);
    });
 
    this.subject.next(2); // will be received by Subscriber 1
  }

  performBehaviorSubjectDemo() {
    this.behaviorSubject.next(11); // will be lost, no subscribers yet
    this.behaviorSubject.next(12); // will be received by Subscriber 1 ,as this last value before subscription
    // BehaviorSubject
    this.behaviorSubject.subscribe(value => {
      console.log('BehaviorSubject Subscriber 1:', value);
      this.behaviorSubjectResult.push(value);
    });
    this.behaviorSubject.next(13); // will be received by Subscriber 1
  }

  performReplaySubjectDemo() {
    this.replaySubject.next(21);
    this.replaySubject.next(22);
    this.replaySubject.next(23);
    // ReplaySubject
    this.replaySubject.subscribe(value => {
      console.log('ReplaySubject Subscriber 1:', value);
      this.replaySubjectResult.push(value);
    });

    this.replaySubject.next(24); // will recieve 23 and 24 because of buffer size 2
  }

  performAsyncSubjectDemo() {
    // AsyncSubject
    this.asyncSubject.next(31);
    this.asyncSubject.next(32);
    this.asyncSubject.next(33);
    this.asyncSubject.complete(); // Only upon completion will the last value be emitted

    this.asyncSubject.subscribe(value => {
      console.log('AsyncSubject Subscriber 1:', value);
      this.asyncSubjectResult.push(value);
    });
  }

}