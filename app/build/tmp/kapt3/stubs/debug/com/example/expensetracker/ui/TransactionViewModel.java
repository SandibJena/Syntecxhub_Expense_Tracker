package com.example.expensetracker.ui;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J6\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$J$\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u000b\u001a\u00020\rH\u0002J\u001c\u0010\'\u001a\b\u0012\u0004\u0012\u00020\u00130\u00072\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007H\u0002J\u0016\u0010(\u001a\u00020\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007H\u0002J\u0006\u0010)\u001a\u00020\rJ\u000e\u0010*\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u0010J\u0006\u0010,\u001a\u00020\u001bJ\u000e\u0010-\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020\rR\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\r0\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\nR\u001d\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\nR\u001d\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\n\u00a8\u0006/"}, d2 = {"Lcom/example/expensetracker/ui/TransactionViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/example/expensetracker/data/repository/TransactionRepository;", "(Lcom/example/expensetracker/data/repository/TransactionRepository;)V", "categories", "Landroidx/lifecycle/LiveData;", "", "", "getCategories", "()Landroidx/lifecycle/LiveData;", "filterState", "Landroidx/lifecycle/MutableLiveData;", "Lcom/example/expensetracker/ui/model/FilterState;", "kotlin.jvm.PlatformType", "filteredTransactions", "Lcom/example/expensetracker/data/model/TransactionEntity;", "getFilteredTransactions", "monthlySpending", "Lcom/example/expensetracker/ui/model/MonthlySpendingEntry;", "getMonthlySpending", "summaryState", "Lcom/example/expensetracker/ui/model/SummaryState;", "getSummaryState", "transactions", "getTransactions", "addTransaction", "", "title", "amount", "", "category", "note", "dateMillis", "", "transactionType", "Lcom/example/expensetracker/data/model/TransactionType;", "applyFilters", "source", "buildMonthlySpending", "buildSummary", "currentFilterState", "deleteTransaction", "transaction", "resetFilters", "updateFilters", "state", "app_debug"})
public final class TransactionViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.expensetracker.data.repository.TransactionRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.example.expensetracker.data.model.TransactionEntity>> transactions = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<java.lang.String>> categories = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.example.expensetracker.ui.model.FilterState> filterState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.example.expensetracker.data.model.TransactionEntity>> filteredTransactions = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.example.expensetracker.ui.model.SummaryState> summaryState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.example.expensetracker.ui.model.MonthlySpendingEntry>> monthlySpending = null;
    
    public TransactionViewModel(@org.jetbrains.annotations.NotNull()
    com.example.expensetracker.data.repository.TransactionRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.example.expensetracker.data.model.TransactionEntity>> getTransactions() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<java.lang.String>> getCategories() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.example.expensetracker.data.model.TransactionEntity>> getFilteredTransactions() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.example.expensetracker.ui.model.SummaryState> getSummaryState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.example.expensetracker.ui.model.MonthlySpendingEntry>> getMonthlySpending() {
        return null;
    }
    
    public final void updateFilters(@org.jetbrains.annotations.NotNull()
    com.example.expensetracker.ui.model.FilterState state) {
    }
    
    public final void resetFilters() {
    }
    
    public final void addTransaction(@org.jetbrains.annotations.NotNull()
    java.lang.String title, double amount, @org.jetbrains.annotations.NotNull()
    java.lang.String category, @org.jetbrains.annotations.NotNull()
    java.lang.String note, long dateMillis, @org.jetbrains.annotations.NotNull()
    com.example.expensetracker.data.model.TransactionType transactionType) {
    }
    
    public final void deleteTransaction(@org.jetbrains.annotations.NotNull()
    com.example.expensetracker.data.model.TransactionEntity transaction) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.expensetracker.ui.model.FilterState currentFilterState() {
        return null;
    }
    
    private final java.util.List<com.example.expensetracker.data.model.TransactionEntity> applyFilters(java.util.List<com.example.expensetracker.data.model.TransactionEntity> source, com.example.expensetracker.ui.model.FilterState filterState) {
        return null;
    }
    
    private final com.example.expensetracker.ui.model.SummaryState buildSummary(java.util.List<com.example.expensetracker.data.model.TransactionEntity> transactions) {
        return null;
    }
    
    private final java.util.List<com.example.expensetracker.ui.model.MonthlySpendingEntry> buildMonthlySpending(java.util.List<com.example.expensetracker.data.model.TransactionEntity> transactions) {
        return null;
    }
}