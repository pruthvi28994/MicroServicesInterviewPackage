import { Pipe, PipeTransform } from '@angular/core';

@Pipe({
  name: 'camelCase',
  standalone: true
})
export class CamelCasePipe implements PipeTransform {

  transform(value: string, ...args: unknown[]): unknown {
    if (!value) return '';
    return this.toCamelCase(value);

  }

  toCamelCase(str: String): String {
    return str
      .toLowerCase()
      .replace(/[-_ ]+([a-z])/g, (_, char) => char.toUpperCase());
  }


}
