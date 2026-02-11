/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public final class dlls
implements dkfe,
dkff {
    public final String a;
    public final djrr b;
    public final List c;
    public final fdae d;
    private final String e;

    public dlls(String string, String string2, djrr djrr2, List list, fdae fdae2) {
        string2.getClass();
        this.e = string;
        this.a = string2;
        this.b = djrr2;
        this.c = list;
        this.d = fdae2;
    }

    public /* synthetic */ dlls(String string, String string2, djrr djrr2, List list, fdae fdae2, int n) {
        if ((n & 8) != 0) {
            list = fcvo.a;
        }
        if ((n & 4) != 0) {
            djrr2 = null;
        }
        if ((n & 0x10) != 0) {
            fdae2 = null;
        }
        this(string, string2, djrr2, list, fdae2);
    }

    @Override
    public final String b() {
        throw null;
    }

    public final boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof dlls)) {
            return false;
        }
        object = (dlls)object;
        if (!fdbq.f(this.e, ((dlls)object).e)) {
            return false;
        }
        if (!fdbq.f(this.a, ((dlls)object).a)) {
            return false;
        }
        if (this.b != ((dlls)object).b) {
            return false;
        }
        if (!fdbq.f(this.c, ((dlls)object).c)) {
            return false;
        }
        return fdbq.f(this.d, ((dlls)object).d);
    }

    public final int hashCode() {
        int n = this.e.hashCode();
        int n2 = this.a.hashCode();
        Object object = this.b;
        int n3 = 0;
        int n4 = object == null ? 0 : ((Enum)object).hashCode();
        int n5 = ((Object)this.c).hashCode();
        object = this.d;
        if (object != null) {
            n3 = object.hashCode();
        }
        return (((n * 31 + n2) * 31 + n4) * 31 + n5) * 31 + n3;
    }

    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder("ToolstoneUiData(id=");
        stringBuilder.append(this.e);
        stringBuilder.append(", text=");
        stringBuilder.append(this.a);
        stringBuilder.append(", icon=");
        stringBuilder.append((Object)this.b);
        stringBuilder.append(", annotations=");
        stringBuilder.append(this.c);
        stringBuilder.append(", onClose=");
        stringBuilder.append(this.d);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
