export class UnknownCheeseError extends Error {
  constructor(cheese: string) {
    super(`Fromage inconnu : ${cheese}`);
    this.name = 'UnknownCheeseError';
  }
}

export class NoGuestsError extends Error {
  constructor() {
    super('Pas de raclette sans convives !');
    this.name = 'NoGuestsError';
  }
}

export class DuplicateGuestError extends Error {
  constructor(name: string) {
    super(`Le convive ${name} est déjà inscrit`);
    this.name = 'DuplicateGuestError';
  }
}
