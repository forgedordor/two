/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 */
import java.util.Locale;

public final class pij {
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final String e;
    public final int f;
    public final int g;

    public pij(String string, String string2, boolean bl, int n, String string3, int n2) {
        this.a = string;
        this.b = string2;
        this.c = bl;
        this.d = n;
        this.e = string3;
        this.f = n2;
        string = string2.toUpperCase(Locale.ROOT);
        string.getClass();
        if (fdgn.K(string, "INT")) {
            n = 3;
        } else {
            bl = fdgn.K(string, "CHAR");
            n = n2 = 2;
            if (!bl) {
                n = n2;
                if (!fdgn.K(string, "CLOB")) {
                    if (fdgn.K(string, "TEXT")) {
                        n = n2;
                    } else if (fdgn.K(string, "BLOB")) {
                        n = 5;
                    } else {
                        bl = fdgn.K(string, "REAL");
                        n = n2 = 4;
                        if (!bl) {
                            n = n2;
                            if (!fdgn.K(string, "FLOA")) {
                                n = fdgn.K(string, "DOUB") ? n2 : 1;
                            }
                        }
                    }
                }
            }
        }
        this.g = n;
    }

    public final boolean a() {
        return this.d > 0;
    }

    public final boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof pij)) {
            return false;
        }
        boolean bl = this.a();
        if (bl != ((pij)(object = (pij)object)).a()) {
            return false;
        }
        if (!fdbq.f(this.a, ((pij)object).a)) {
            return false;
        }
        if (this.c != ((pij)object).c) {
            return false;
        }
        String string = this.e;
        String string2 = ((pij)object).e;
        int n = this.f;
        if (n == 1 && ((pij)object).f == 2 && string != null && !pip.e(string, string2)) {
            return false;
        }
        if (n == 2 && ((pij)object).f == 1 && string2 != null && !pip.e(string2, string)) {
            return false;
        }
        if (n == ((pij)object).f && (string != null ? !pip.e(string, string2) : string2 != null)) {
            return false;
        }
        return this.g == ((pij)object).g;
    }

    public final int hashCode() {
        int n = this.a.hashCode();
        int n2 = true != this.c ? 1237 : 1231;
        return ((n * 31 + this.g) * 31 + n2) * 31 + this.d;
    }

    public final String toString() {
        String string;
        StringBuilder stringBuilder = new StringBuilder("\n            |Column {\n            |   name = '");
        stringBuilder.append(this.a);
        stringBuilder.append("',\n            |   type = '");
        stringBuilder.append(this.b);
        stringBuilder.append("',\n            |   affinity = '");
        stringBuilder.append(this.g);
        stringBuilder.append("',\n            |   notNull = '");
        stringBuilder.append(this.c);
        stringBuilder.append("',\n            |   primaryKeyPosition = '");
        stringBuilder.append(this.d);
        stringBuilder.append("',\n            |   defaultValue = '");
        String string2 = string = this.e;
        if (string == null) {
            string2 = "undefined";
        }
        stringBuilder.append(string2);
        stringBuilder.append("'\n            |}\n        ");
        return fdgn.d(fdgn.e(stringBuilder.toString()));
    }
}
