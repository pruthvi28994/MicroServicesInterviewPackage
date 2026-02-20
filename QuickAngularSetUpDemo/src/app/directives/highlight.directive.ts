import { AfterViewInit, Directive, ElementRef, HostListener } from '@angular/core';

@Directive({
  selector: '[highlight]',
  standalone: true
})
export class HighlightDirective implements AfterViewInit {

  constructor(private elementRef: ElementRef) { }

  // This lifecycle hook is called after the component's view has been fully initialized

  ngAfterViewInit(): void {
    this.highlight('yellow');
  }

  // HostListener decorators listen for mouseenter and mouseleave events on the host element
  @HostListener('mouseenter') onMouseEnter() {
    this.highlight('red');
  }

  // When the mouse leaves the element, the background color is reset to an empty string (default)
  @HostListener('mouseleave') onMouseLeave() {
    this.highlight('');
  }

  private highlight(color: string) {
    this.elementRef.nativeElement.style.backgroundColor = color;
  }


}
