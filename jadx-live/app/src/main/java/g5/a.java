package g5;

import android.database.Cursor;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements f5.a {
    private final Cursor _cursor;

    public a(Cursor _cursor) {
        s.g(_cursor, "_cursor");
        this._cursor = _cursor;
    }

    @Override // f5.a
    public int getCount() {
        return this._cursor.getCount();
    }

    @Override // f5.a
    public float getFloat(String column) {
        s.g(column, "column");
        Cursor cursor = this._cursor;
        return cursor.getFloat(cursor.getColumnIndex(column));
    }

    @Override // f5.a
    public int getInt(String column) {
        s.g(column, "column");
        Cursor cursor = this._cursor;
        return cursor.getInt(cursor.getColumnIndex(column));
    }

    @Override // f5.a
    public long getLong(String column) {
        s.g(column, "column");
        Cursor cursor = this._cursor;
        return cursor.getLong(cursor.getColumnIndex(column));
    }

    @Override // f5.a
    public Float getOptFloat(String column) {
        s.g(column, "column");
        int columnIndex = this._cursor.getColumnIndex(column);
        if (this._cursor.isNull(columnIndex)) {
            return null;
        }
        return Float.valueOf(this._cursor.getFloat(columnIndex));
    }

    @Override // f5.a
    public Integer getOptInt(String column) {
        s.g(column, "column");
        int columnIndex = this._cursor.getColumnIndex(column);
        if (this._cursor.isNull(columnIndex)) {
            return null;
        }
        return Integer.valueOf(this._cursor.getInt(columnIndex));
    }

    @Override // f5.a
    public Long getOptLong(String column) {
        s.g(column, "column");
        int columnIndex = this._cursor.getColumnIndex(column);
        if (this._cursor.isNull(columnIndex)) {
            return null;
        }
        return Long.valueOf(this._cursor.getLong(columnIndex));
    }

    @Override // f5.a
    public String getOptString(String column) {
        s.g(column, "column");
        int columnIndex = this._cursor.getColumnIndex(column);
        if (this._cursor.isNull(columnIndex)) {
            return null;
        }
        return this._cursor.getString(columnIndex);
    }

    @Override // f5.a
    public String getString(String column) {
        s.g(column, "column");
        Cursor cursor = this._cursor;
        String string = cursor.getString(cursor.getColumnIndex(column));
        s.f(string, "getString(...)");
        return string;
    }

    @Override // f5.a
    public boolean moveToFirst() {
        return this._cursor.moveToFirst();
    }

    @Override // f5.a
    public boolean moveToNext() {
        return this._cursor.moveToNext();
    }
}
