package g5;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.SystemClock;
import ba.y;
import com.onesignal.session.internal.outcomes.impl.o;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class c extends SQLiteOpenHelper implements f5.c {
    private static final String COMMA_SEP = ",";
    private static final String DATABASE_NAME = "OneSignal.db";
    private static final int DB_OPEN_RETRY_BACKOFF = 400;
    private static final int DB_OPEN_RETRY_MAX = 5;
    private static final int DB_VERSION = 9;
    public static final int DEFAULT_TTL_IF_NOT_IN_PAYLOAD = 259200;
    private static final String FLOAT_TYPE = " FLOAT";
    private static final String INTEGER_PRIMARY_KEY_TYPE = " INTEGER PRIMARY KEY";
    private static final String INT_TYPE = " INTEGER";
    private static final String SQL_CREATE_ENTRIES = "CREATE TABLE notification (_id INTEGER PRIMARY KEY,notification_id TEXT,android_notification_id INTEGER,group_id TEXT,collapse_id TEXT,is_summary INTEGER DEFAULT 0,opened INTEGER DEFAULT 0,dismissed INTEGER DEFAULT 0,title TEXT,message TEXT,full_data TEXT,created_time TIMESTAMP DEFAULT (strftime('%s', 'now')),expire_time TIMESTAMP);";
    private static final String SQL_CREATE_IN_APP_MESSAGE_ENTRIES = "CREATE TABLE in_app_message (_id INTEGER PRIMARY KEY,display_quantity INTEGER,last_display INTEGER,message_id TEXT,displayed_in_session INTEGER,click_ids TEXT);";
    private static final String TEXT_TYPE = " TEXT";
    private static final String TIMESTAMP_TYPE = " TIMESTAMP";
    private final o _outcomeTableProvider;
    public static final a Companion = new a(null);
    private static final Object LOCK = new Object();
    private static final String[] SQL_INDEX_ENTRIES = {"CREATE INDEX notification_notification_id_idx ON notification(notification_id); ", "CREATE INDEX notification_android_notification_id_idx ON notification(android_notification_id); ", "CREATE INDEX notification_group_id_idx ON notification(group_id); ", "CREATE INDEX notification_collapse_id_idx ON notification(collapse_id); ", "CREATE INDEX notification_created_time_idx ON notification(created_time); ", "CREATE INDEX notification_expire_time_idx ON notification(expire_time); "};

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ c(o oVar, Context context, int i10, int i11, k kVar) {
        this(oVar, context, (i11 & 4) != 0 ? 9 : i10);
    }

    private final SQLiteDatabase getSQLiteDatabase() {
        SQLiteDatabase writableDatabase;
        synchronized (LOCK) {
            try {
                writableDatabase = getWritableDatabase();
                s.d(writableDatabase);
            } catch (SQLiteCantOpenDatabaseException e) {
                throw e;
            } catch (SQLiteDatabaseLockedException e10) {
                throw e10;
            }
        }
        return writableDatabase;
    }

    private final SQLiteDatabase getSQLiteDatabaseWithRetries() {
        SQLiteDatabase sQLiteDatabase;
        synchronized (LOCK) {
            int i10 = 0;
            while (true) {
                try {
                    sQLiteDatabase = getSQLiteDatabase();
                } catch (SQLiteCantOpenDatabaseException e) {
                    i10++;
                    if (i10 >= 5) {
                        throw e;
                    }
                    SystemClock.sleep(i10 * DB_OPEN_RETRY_BACKOFF);
                } catch (SQLiteDatabaseLockedException e10) {
                    i10++;
                    if (i10 >= 5) {
                        throw e10;
                    }
                    SystemClock.sleep(i10 * DB_OPEN_RETRY_BACKOFF);
                }
            }
        }
        return sQLiteDatabase;
    }

    private final synchronized void internalOnUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        if (i10 < 2 && i11 >= 2) {
            try {
                upgradeToV2(sQLiteDatabase);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i10 < 3 && i11 >= 3) {
            upgradeToV3(sQLiteDatabase);
        }
        if (i10 < 4 && i11 >= 4) {
            upgradeToV4(sQLiteDatabase);
        }
        if (i10 < 5 && i11 >= 5) {
            upgradeToV5(sQLiteDatabase);
        }
        if (i10 == 5 && i11 >= 6) {
            upgradeFromV5ToV6(sQLiteDatabase);
        }
        if (i10 < 7 && i11 >= 7) {
            upgradeToV7(sQLiteDatabase);
        }
        if (i10 < 8 && i11 >= 8) {
            upgradeToV8(sQLiteDatabase);
        }
        if (i10 < 9 && i11 >= 9) {
            upgradeToV9(sQLiteDatabase);
        }
    }

    private final void safeExecSQL(SQLiteDatabase sQLiteDatabase, String str) {
        try {
            sQLiteDatabase.execSQL(str);
        } catch (SQLiteException e) {
            e.printStackTrace();
        }
    }

    private final void upgradeFromV5ToV6(SQLiteDatabase sQLiteDatabase) {
        this._outcomeTableProvider.upgradeOutcomeTableRevision1To2(sQLiteDatabase);
    }

    private final void upgradeToV2(SQLiteDatabase sQLiteDatabase) {
        safeExecSQL(sQLiteDatabase, "ALTER TABLE notification ADD COLUMN collapse_id TEXT;");
        safeExecSQL(sQLiteDatabase, "CREATE INDEX notification_group_id_idx ON notification(group_id); ");
    }

    private final void upgradeToV3(SQLiteDatabase sQLiteDatabase) {
        safeExecSQL(sQLiteDatabase, "ALTER TABLE notification ADD COLUMN expire_time TIMESTAMP;");
        safeExecSQL(sQLiteDatabase, "UPDATE notification SET expire_time = created_time + 259200;");
        safeExecSQL(sQLiteDatabase, "CREATE INDEX notification_expire_time_idx ON notification(expire_time); ");
    }

    private final void upgradeToV4(SQLiteDatabase sQLiteDatabase) {
        safeExecSQL(sQLiteDatabase, "CREATE TABLE outcome (_id INTEGER PRIMARY KEY,notification_ids TEXT,name TEXT,session TEXT,params TEXT,timestamp TIMESTAMP);");
    }

    private final void upgradeToV5(SQLiteDatabase sQLiteDatabase) {
        safeExecSQL(sQLiteDatabase, "CREATE TABLE cached_unique_outcome_notification (_id INTEGER PRIMARY KEY,notification_id TEXT,name TEXT);");
        upgradeFromV5ToV6(sQLiteDatabase);
    }

    private final void upgradeToV7(SQLiteDatabase sQLiteDatabase) {
        safeExecSQL(sQLiteDatabase, SQL_CREATE_IN_APP_MESSAGE_ENTRIES);
    }

    private final synchronized void upgradeToV8(SQLiteDatabase sQLiteDatabase) {
        this._outcomeTableProvider.upgradeOutcomeTableRevision2To3(sQLiteDatabase);
        this._outcomeTableProvider.upgradeCacheOutcomeTableRevision1To2(sQLiteDatabase);
    }

    private final void upgradeToV9(SQLiteDatabase sQLiteDatabase) {
        this._outcomeTableProvider.upgradeOutcomeTableRevision3To4(sQLiteDatabase);
    }

    @Override // f5.c
    public void delete(String table, String str, String[] strArr) {
        s.g(table, "table");
        synchronized (LOCK) {
            SQLiteDatabase sQLiteDatabaseWithRetries = getSQLiteDatabaseWithRetries();
            try {
                try {
                    sQLiteDatabaseWithRetries.beginTransaction();
                    sQLiteDatabaseWithRetries.delete(table, str, strArr);
                    sQLiteDatabaseWithRetries.setTransactionSuccessful();
                } catch (SQLiteException e) {
                    com.onesignal.debug.internal.logging.b.error("Error deleting on table: " + table + " with whereClause: " + str + " and whereArgs: " + strArr, e);
                } catch (IllegalStateException e10) {
                    com.onesignal.debug.internal.logging.b.error("Error under delete transaction under table: " + table + " with whereClause: " + str + " and whereArgs: " + strArr, e10);
                }
                try {
                    sQLiteDatabaseWithRetries.endTransaction();
                } catch (SQLiteException e11) {
                    com.onesignal.debug.internal.logging.b.error("Error closing transaction! ", e11);
                } catch (IllegalStateException e12) {
                    com.onesignal.debug.internal.logging.b.error("Error closing transaction! ", e12);
                }
            } catch (Throwable th) {
                try {
                    sQLiteDatabaseWithRetries.endTransaction();
                } catch (SQLiteException e13) {
                    com.onesignal.debug.internal.logging.b.error("Error closing transaction! ", e13);
                } catch (IllegalStateException e14) {
                    com.onesignal.debug.internal.logging.b.error("Error closing transaction! ", e14);
                }
                throw th;
            }
        }
    }

    @Override // f5.c
    public void insert(String table, String str, ContentValues contentValues) {
        s.g(table, "table");
        synchronized (LOCK) {
            SQLiteDatabase sQLiteDatabaseWithRetries = getSQLiteDatabaseWithRetries();
            try {
                try {
                    sQLiteDatabaseWithRetries.beginTransaction();
                    sQLiteDatabaseWithRetries.insert(table, str, contentValues);
                    sQLiteDatabaseWithRetries.setTransactionSuccessful();
                } catch (SQLiteException e) {
                    com.onesignal.debug.internal.logging.b.error("Error inserting on table: " + table + " with nullColumnHack: " + str + " and values: " + contentValues, e);
                } catch (IllegalStateException e10) {
                    com.onesignal.debug.internal.logging.b.error("Error under inserting transaction under table: " + table + " with nullColumnHack: " + str + " and values: " + contentValues, e10);
                }
                try {
                    sQLiteDatabaseWithRetries.endTransaction();
                } catch (SQLiteException e11) {
                    com.onesignal.debug.internal.logging.b.error("Error closing transaction! ", e11);
                } catch (IllegalStateException e12) {
                    com.onesignal.debug.internal.logging.b.error("Error closing transaction! ", e12);
                }
            } catch (Throwable th) {
                try {
                    sQLiteDatabaseWithRetries.endTransaction();
                } catch (SQLiteException e13) {
                    com.onesignal.debug.internal.logging.b.error("Error closing transaction! ", e13);
                } catch (IllegalStateException e14) {
                    com.onesignal.debug.internal.logging.b.error("Error closing transaction! ", e14);
                }
                throw th;
            }
        }
    }

    @Override // f5.c
    public void insertOrThrow(String table, String str, ContentValues contentValues) throws SQLException {
        s.g(table, "table");
        synchronized (LOCK) {
            SQLiteDatabase sQLiteDatabaseWithRetries = getSQLiteDatabaseWithRetries();
            try {
                try {
                    sQLiteDatabaseWithRetries.beginTransaction();
                    sQLiteDatabaseWithRetries.insertOrThrow(table, str, contentValues);
                    sQLiteDatabaseWithRetries.setTransactionSuccessful();
                } catch (SQLiteException e) {
                    com.onesignal.debug.internal.logging.b.error("Error inserting or throw on table: " + table + " with nullColumnHack: " + str + " and values: " + contentValues, e);
                } catch (IllegalStateException e10) {
                    com.onesignal.debug.internal.logging.b.error("Error under inserting or throw transaction under table: " + table + " with nullColumnHack: " + str + " and values: " + contentValues, e10);
                }
                try {
                    sQLiteDatabaseWithRetries.endTransaction();
                } catch (SQLiteException e11) {
                    com.onesignal.debug.internal.logging.b.error("Error closing transaction! ", e11);
                } catch (IllegalStateException e12) {
                    com.onesignal.debug.internal.logging.b.error("Error closing transaction! ", e12);
                }
            } catch (Throwable th) {
                try {
                    sQLiteDatabaseWithRetries.endTransaction();
                } catch (SQLiteException e13) {
                    com.onesignal.debug.internal.logging.b.error("Error closing transaction! ", e13);
                } catch (IllegalStateException e14) {
                    com.onesignal.debug.internal.logging.b.error("Error closing transaction! ", e14);
                }
                throw th;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db) {
        s.g(db, "db");
        db.execSQL(SQL_CREATE_ENTRIES);
        db.execSQL("CREATE TABLE outcome (_id INTEGER PRIMARY KEY,notification_influence_type TEXT,iam_influence_type TEXT,notification_ids TEXT,iam_ids TEXT,name TEXT,timestamp TIMESTAMP,weight FLOAT,session_time INTEGER);");
        db.execSQL("CREATE TABLE cached_unique_outcome (_id INTEGER PRIMARY KEY,channel_influence_id TEXT,channel_type TEXT,name TEXT);");
        db.execSQL(SQL_CREATE_IN_APP_MESSAGE_ENTRIES);
        for (String str : SQL_INDEX_ENTRIES) {
            db.execSQL(str);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase db, int i10, int i11) throws IOException {
        s.g(db, "db");
        com.onesignal.debug.internal.logging.b.warn$default("SDK version rolled back! Clearing OneSignal.db as it could be in an unexpected state.", null, 2, null);
        Cursor cursorRawQuery = db.rawQuery("SELECT name FROM sqlite_master WHERE type='table'", null);
        try {
            ArrayList arrayList = new ArrayList(cursorRawQuery.getCount());
            while (cursorRawQuery.moveToNext()) {
                String string = cursorRawQuery.getString(0);
                s.f(string, "getString(...)");
                arrayList.add(string);
            }
            int size = arrayList.size();
            int i12 = 0;
            while (i12 < size) {
                Object obj = arrayList.get(i12);
                i12++;
                String str = (String) obj;
                if (!y.s(str, "sqlite_", false)) {
                    db.execSQL("DROP TABLE IF EXISTS " + str);
                }
            }
            cursorRawQuery.close();
            onCreate(db);
        } finally {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase db, int i10, int i11) {
        s.g(db, "db");
        com.onesignal.debug.internal.logging.b.debug$default("OneSignal Database onUpgrade from: " + i10 + " to: " + i11, null, 2, null);
        try {
            internalOnUpgrade(db, i10, i11);
        } catch (SQLiteException e) {
            com.onesignal.debug.internal.logging.b.error("Error in upgrade, migration may have already run! Skipping!", e);
        }
    }

    @Override // f5.c
    public void query(String table, String[] strArr, String str, String[] strArr2, String str2, String str3, String str4, String str5, s9.c action) throws IOException {
        Cursor cursorQuery;
        s.g(table, "table");
        s.g(action, "action");
        synchronized (LOCK) {
            try {
                if (str5 == null) {
                    cursorQuery = getSQLiteDatabaseWithRetries().query(table, strArr, str, strArr2, str2, str3, str4);
                    s.f(cursorQuery, "query(...)");
                } else {
                    cursorQuery = getSQLiteDatabaseWithRetries().query(table, strArr, str, strArr2, str2, str3, str4, str5);
                    s.f(cursorQuery, "query(...)");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            action.invoke(new g5.a(cursorQuery));
            cursorQuery.close();
        } finally {
        }
    }

    @Override // f5.c
    public int update(String table, ContentValues values, String str, String[] strArr) {
        s.g(table, "table");
        s.g(values, "values");
        String string = values.toString();
        s.f(string, "toString(...)");
        int iUpdate = 0;
        if (string.length() == 0) {
            return 0;
        }
        synchronized (LOCK) {
            SQLiteDatabase sQLiteDatabaseWithRetries = getSQLiteDatabaseWithRetries();
            try {
                try {
                    sQLiteDatabaseWithRetries.beginTransaction();
                    iUpdate = sQLiteDatabaseWithRetries.update(table, values, str, strArr);
                    sQLiteDatabaseWithRetries.setTransactionSuccessful();
                } catch (SQLiteException e) {
                    com.onesignal.debug.internal.logging.b.error("Error updating on table: " + table + " with whereClause: " + str + " and whereArgs: " + strArr, e);
                } catch (IllegalStateException e10) {
                    com.onesignal.debug.internal.logging.b.error("Error under update transaction under table: " + table + " with whereClause: " + str + " and whereArgs: " + strArr, e10);
                }
                try {
                    try {
                        sQLiteDatabaseWithRetries.endTransaction();
                    } catch (SQLiteException e11) {
                        com.onesignal.debug.internal.logging.b.error("Error closing transaction! ", e11);
                    }
                } catch (IllegalStateException e12) {
                    com.onesignal.debug.internal.logging.b.error("Error closing transaction! ", e12);
                }
            } catch (Throwable th) {
                try {
                    try {
                        sQLiteDatabaseWithRetries.endTransaction();
                    } catch (SQLiteException e13) {
                        com.onesignal.debug.internal.logging.b.error("Error closing transaction! ", e13);
                    }
                } catch (IllegalStateException e14) {
                    com.onesignal.debug.internal.logging.b.error("Error closing transaction! ", e14);
                }
                throw th;
            }
        }
        return iUpdate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(o _outcomeTableProvider, Context context, int i10) {
        super(context, DATABASE_NAME, (SQLiteDatabase.CursorFactory) null, i10);
        s.g(_outcomeTableProvider, "_outcomeTableProvider");
        this._outcomeTableProvider = _outcomeTableProvider;
    }
}
