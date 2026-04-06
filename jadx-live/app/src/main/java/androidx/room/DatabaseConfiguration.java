package androidx.room;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.RestrictTo;
import androidx.room.RoomDatabase;
import androidx.room.migration.AutoMigrationSpec;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import e9.p0;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public class DatabaseConfiguration {
    public final boolean allowDestructiveMigrationOnDowngrade;
    public final boolean allowMainThreadQueries;
    public final List<AutoMigrationSpec> autoMigrationSpecs;
    public final List<RoomDatabase.Callback> callbacks;
    public final Context context;
    public final String copyFromAssetPath;
    public final File copyFromFile;
    public final Callable<InputStream> copyFromInputStream;
    public final RoomDatabase.JournalMode journalMode;
    public final RoomDatabase.MigrationContainer migrationContainer;
    private final Set<Integer> migrationNotRequiredFrom;
    public final boolean multiInstanceInvalidation;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final Intent multiInstanceInvalidationServiceIntent;
    public final String name;
    public final RoomDatabase.PrepackagedDatabaseCallback prepackagedDatabaseCallback;
    public final Executor queryExecutor;
    public final boolean requireMigration;
    public final SupportSQLiteOpenHelper.Factory sqliteOpenHelperFactory;
    public final Executor transactionExecutor;
    public final List<Object> typeConverters;

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"LambdaLast"})
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public DatabaseConfiguration(Context context, String str, SupportSQLiteOpenHelper.Factory sqliteOpenHelperFactory, RoomDatabase.MigrationContainer migrationContainer, List<? extends RoomDatabase.Callback> list, boolean z10, RoomDatabase.JournalMode journalMode, Executor queryExecutor, Executor transactionExecutor, Intent intent, boolean z11, boolean z12, Set<Integer> set, String str2, File file, Callable<InputStream> callable, RoomDatabase.PrepackagedDatabaseCallback prepackagedDatabaseCallback, List<? extends Object> typeConverters, List<? extends AutoMigrationSpec> autoMigrationSpecs) {
        s.g(context, "context");
        s.g(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        s.g(migrationContainer, "migrationContainer");
        s.g(journalMode, "journalMode");
        s.g(queryExecutor, "queryExecutor");
        s.g(transactionExecutor, "transactionExecutor");
        s.g(typeConverters, "typeConverters");
        s.g(autoMigrationSpecs, "autoMigrationSpecs");
        this.context = context;
        this.name = str;
        this.sqliteOpenHelperFactory = sqliteOpenHelperFactory;
        this.migrationContainer = migrationContainer;
        this.callbacks = list;
        this.allowMainThreadQueries = z10;
        this.journalMode = journalMode;
        this.queryExecutor = queryExecutor;
        this.transactionExecutor = transactionExecutor;
        this.multiInstanceInvalidationServiceIntent = intent;
        this.requireMigration = z11;
        this.allowDestructiveMigrationOnDowngrade = z12;
        this.migrationNotRequiredFrom = set;
        this.copyFromAssetPath = str2;
        this.copyFromFile = file;
        this.copyFromInputStream = callable;
        this.prepackagedDatabaseCallback = prepackagedDatabaseCallback;
        this.typeConverters = typeConverters;
        this.autoMigrationSpecs = autoMigrationSpecs;
        this.multiInstanceInvalidation = intent != null;
    }

    public boolean isMigrationRequired(int i10, int i11) {
        Set<Integer> set;
        return (i10 <= i11 || !this.allowDestructiveMigrationOnDowngrade) && this.requireMigration && ((set = this.migrationNotRequiredFrom) == null || !set.contains(Integer.valueOf(i10)));
    }

    @d9.e
    public boolean isMigrationRequiredFrom(int i10) {
        return isMigrationRequired(i10, i10 + 1);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @d9.e
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public DatabaseConfiguration(Context context, String str, SupportSQLiteOpenHelper.Factory sqliteOpenHelperFactory, RoomDatabase.MigrationContainer migrationContainer, List<? extends RoomDatabase.Callback> list, boolean z10, RoomDatabase.JournalMode journalMode, Executor queryExecutor, boolean z11, Set<Integer> set) {
        s.g(context, "context");
        s.g(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        s.g(migrationContainer, "migrationContainer");
        s.g(journalMode, "journalMode");
        s.g(queryExecutor, "queryExecutor");
        p0 p0Var = p0.f1915j;
        this(context, str, sqliteOpenHelperFactory, migrationContainer, list, z10, journalMode, queryExecutor, queryExecutor, (Intent) null, z11, false, set, (String) null, (File) null, (Callable<InputStream>) null, (RoomDatabase.PrepackagedDatabaseCallback) null, (List<? extends Object>) p0Var, (List<? extends AutoMigrationSpec>) p0Var);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @d9.e
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public DatabaseConfiguration(Context context, String str, SupportSQLiteOpenHelper.Factory sqliteOpenHelperFactory, RoomDatabase.MigrationContainer migrationContainer, List<? extends RoomDatabase.Callback> list, boolean z10, RoomDatabase.JournalMode journalMode, Executor queryExecutor, Executor transactionExecutor, boolean z11, boolean z12, boolean z13, Set<Integer> set) {
        s.g(context, "context");
        s.g(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        s.g(migrationContainer, "migrationContainer");
        s.g(journalMode, "journalMode");
        s.g(queryExecutor, "queryExecutor");
        s.g(transactionExecutor, "transactionExecutor");
        Intent intent = z11 ? new Intent(context, (Class<?>) MultiInstanceInvalidationService.class) : null;
        p0 p0Var = p0.f1915j;
        this(context, str, sqliteOpenHelperFactory, migrationContainer, list, z10, journalMode, queryExecutor, transactionExecutor, intent, z12, z13, set, (String) null, (File) null, (Callable<InputStream>) null, (RoomDatabase.PrepackagedDatabaseCallback) null, p0Var, p0Var);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @d9.e
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public DatabaseConfiguration(Context context, String str, SupportSQLiteOpenHelper.Factory sqliteOpenHelperFactory, RoomDatabase.MigrationContainer migrationContainer, List<? extends RoomDatabase.Callback> list, boolean z10, RoomDatabase.JournalMode journalMode, Executor queryExecutor, Executor transactionExecutor, boolean z11, boolean z12, boolean z13, Set<Integer> set, String str2, File file) {
        s.g(context, "context");
        s.g(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        s.g(migrationContainer, "migrationContainer");
        s.g(journalMode, "journalMode");
        s.g(queryExecutor, "queryExecutor");
        s.g(transactionExecutor, "transactionExecutor");
        Intent intent = z11 ? new Intent(context, (Class<?>) MultiInstanceInvalidationService.class) : null;
        p0 p0Var = p0.f1915j;
        this(context, str, sqliteOpenHelperFactory, migrationContainer, list, z10, journalMode, queryExecutor, transactionExecutor, intent, z12, z13, set, str2, file, (Callable<InputStream>) null, (RoomDatabase.PrepackagedDatabaseCallback) null, p0Var, p0Var);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @d9.e
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public DatabaseConfiguration(Context context, String str, SupportSQLiteOpenHelper.Factory sqliteOpenHelperFactory, RoomDatabase.MigrationContainer migrationContainer, List<? extends RoomDatabase.Callback> list, boolean z10, RoomDatabase.JournalMode journalMode, Executor queryExecutor, Executor transactionExecutor, boolean z11, boolean z12, boolean z13, Set<Integer> set, String str2, File file, Callable<InputStream> callable) {
        s.g(context, "context");
        s.g(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        s.g(migrationContainer, "migrationContainer");
        s.g(journalMode, "journalMode");
        s.g(queryExecutor, "queryExecutor");
        s.g(transactionExecutor, "transactionExecutor");
        Intent intent = z11 ? new Intent(context, (Class<?>) MultiInstanceInvalidationService.class) : null;
        p0 p0Var = p0.f1915j;
        this(context, str, sqliteOpenHelperFactory, migrationContainer, list, z10, journalMode, queryExecutor, transactionExecutor, intent, z12, z13, set, str2, file, callable, (RoomDatabase.PrepackagedDatabaseCallback) null, p0Var, p0Var);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @d9.e
    @SuppressLint({"LambdaLast"})
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public DatabaseConfiguration(Context context, String str, SupportSQLiteOpenHelper.Factory sqliteOpenHelperFactory, RoomDatabase.MigrationContainer migrationContainer, List<? extends RoomDatabase.Callback> list, boolean z10, RoomDatabase.JournalMode journalMode, Executor queryExecutor, Executor transactionExecutor, boolean z11, boolean z12, boolean z13, Set<Integer> set, String str2, File file, Callable<InputStream> callable, RoomDatabase.PrepackagedDatabaseCallback prepackagedDatabaseCallback) {
        s.g(context, "context");
        s.g(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        s.g(migrationContainer, "migrationContainer");
        s.g(journalMode, "journalMode");
        s.g(queryExecutor, "queryExecutor");
        s.g(transactionExecutor, "transactionExecutor");
        Intent intent = z11 ? new Intent(context, (Class<?>) MultiInstanceInvalidationService.class) : null;
        p0 p0Var = p0.f1915j;
        this(context, str, sqliteOpenHelperFactory, migrationContainer, list, z10, journalMode, queryExecutor, transactionExecutor, intent, z12, z13, set, str2, file, callable, prepackagedDatabaseCallback, p0Var, p0Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @d9.e
    @SuppressLint({"LambdaLast"})
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public DatabaseConfiguration(Context context, String str, SupportSQLiteOpenHelper.Factory sqliteOpenHelperFactory, RoomDatabase.MigrationContainer migrationContainer, List<? extends RoomDatabase.Callback> list, boolean z10, RoomDatabase.JournalMode journalMode, Executor queryExecutor, Executor transactionExecutor, boolean z11, boolean z12, boolean z13, Set<Integer> set, String str2, File file, Callable<InputStream> callable, RoomDatabase.PrepackagedDatabaseCallback prepackagedDatabaseCallback, List<? extends Object> typeConverters) {
        this(context, str, sqliteOpenHelperFactory, migrationContainer, list, z10, journalMode, queryExecutor, transactionExecutor, z11 ? new Intent(context, (Class<?>) MultiInstanceInvalidationService.class) : null, z12, z13, set, str2, file, callable, prepackagedDatabaseCallback, typeConverters, p0.f1915j);
        s.g(context, "context");
        s.g(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        s.g(migrationContainer, "migrationContainer");
        s.g(journalMode, "journalMode");
        s.g(queryExecutor, "queryExecutor");
        s.g(transactionExecutor, "transactionExecutor");
        s.g(typeConverters, "typeConverters");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @d9.e
    @SuppressLint({"LambdaLast"})
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public DatabaseConfiguration(Context context, String str, SupportSQLiteOpenHelper.Factory sqliteOpenHelperFactory, RoomDatabase.MigrationContainer migrationContainer, List<? extends RoomDatabase.Callback> list, boolean z10, RoomDatabase.JournalMode journalMode, Executor queryExecutor, Executor transactionExecutor, boolean z11, boolean z12, boolean z13, Set<Integer> set, String str2, File file, Callable<InputStream> callable, RoomDatabase.PrepackagedDatabaseCallback prepackagedDatabaseCallback, List<? extends Object> typeConverters, List<? extends AutoMigrationSpec> autoMigrationSpecs) {
        this(context, str, sqliteOpenHelperFactory, migrationContainer, list, z10, journalMode, queryExecutor, transactionExecutor, z11 ? new Intent(context, (Class<?>) MultiInstanceInvalidationService.class) : null, z12, z13, set, str2, file, callable, (RoomDatabase.PrepackagedDatabaseCallback) null, typeConverters, autoMigrationSpecs);
        s.g(context, "context");
        s.g(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        s.g(migrationContainer, "migrationContainer");
        s.g(journalMode, "journalMode");
        s.g(queryExecutor, "queryExecutor");
        s.g(transactionExecutor, "transactionExecutor");
        s.g(typeConverters, "typeConverters");
        s.g(autoMigrationSpecs, "autoMigrationSpecs");
    }
}
