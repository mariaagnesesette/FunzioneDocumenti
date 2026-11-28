# Riepilogo ordini

Applicazione Java di esempio che analizza una lista di ordini e restituisce il totale degli importi degli ordini pagati.

## Funzionalità

- filtra gli ordini con stato `PAID`;
- somma gli importi con `BigDecimal`;
- conta il numero di ordini pagati validi;
- restituisce un riepilogo vuoto per una lista `null`;
- scarta ordini `null`, ordini senza stato o importo e importi pari o inferiori a zero;
- include esempi di confronto tra risultato atteso e risultato reale.

Il metodo principale è `OrderService.summarize(List<Order>)`. Il risultato viene rappresentato dalla classe `OrderSummary`, che contiene:

- `sum`: totale degli ordini pagati;
- `counter`: numero degli ordini pagati inclusi nel riepilogo.

## Scelte progettuali

### `BigDecimal`

`BigDecimal` evita problemi di precisione tipici dei valori floating-point e permette di usare importi decimali esatti. Gli importi vengono creati a partire da `String`, ad esempio `new BigDecimal("23.987")`, per evitare imprecisioni nella rappresentazione iniziale.

### Enum `Status`

`Status` limita i valori dello stato agli unici valori consentiti dal dominio: `PAID`, `PENDING` e `CANCELLED`.

### Oggetto `OrderSummary`

`OrderSummary` espone soltanto i metodi getter, perché rappresenta un risultato da leggere e non modificare. Tutte le somme vengono generate dal servizio.

### Identificativo dell'ordine

Ogni istanza di `Order` riceve un identificativo progressivo tramite una variabile statica. La proprietà è utile come esempio e non influenza il riepilogo.

## Regole di validazione

Un ordine viene incluso nel riepilogo solo quando:

- la lista non è `null`;
- l'ordine non è `null`;
- lo stato è `PAID`;
- l'importo non è `null`;
- l'importo è maggiore di zero.

I dati non validi previsti da queste condizioni vengono scartati senza interrompere l'elaborazione.