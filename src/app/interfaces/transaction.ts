export interface Transaction {
    type: '' | 'DEPOSIT' | 'WITHDRAWAL' | 'TRANSFER';
    fromAccount: any;
    confirmFromAccount: any;
    toAccount: any;
    confirmToAccount: any;
    amount: number | null;
}
