package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import android.text.TextUtils;
import j$.util.Optional;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dqpm extends dqpv {
    public final boolean a;
    public final Iterable b;
    public final int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dqpm(String str, int i, Iterable iterable, boolean z) {
        super(str);
        this.c = i;
        this.b = iterable;
        this.a = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean h(String str) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals((String) it.next(), str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean i(Iterable iterable) {
        return !ekpg.c(ekpg.e(this.b), ekpg.e(iterable)).isEmpty();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqyq
    public final void a(dqxp dqxpVar, StringBuilder sb, List list) {
        b(dqxpVar, sb);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqyq
    public final void b(dqxp dqxpVar, StringBuilder sb) {
        sb.append(String.format(Locale.US, "(%s %s (%s))", f(dqxpVar.a()), g(this.c), new ejwc(",").b(ekis.f(this.b, new ejvr() { // from class: dqpl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                String str = (String) obj;
                return str == null ? "NULL" : this.a.a ? str : DatabaseUtils.sqlEscapeString(str);
            }
        }))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
    @Override // defpackage.dqyq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final boolean c(dqwg dqwgVar, dqyq dqyqVar) {
        Optional optionalOf;
        if ((dqyqVar instanceof dqpv) && dqwgVar.a(this.d).equals(((dqpv) dqyqVar).d)) {
            if (dqyqVar instanceof dqpj) {
                dqpj dqpjVar = (dqpj) dqyqVar;
                int i = dqpjVar.b - 1;
                optionalOf = i != 0 ? i != 1 ? Optional.empty() : Optional.of(Boolean.valueOf(!h(dqpjVar.a))) : Optional.of(Boolean.valueOf(h(dqpjVar.a)));
                if (optionalOf.isPresent()) {
                    return this.c + (-1) != 2 ? ((Boolean) optionalOf.get()).booleanValue() : !((Boolean) optionalOf.get()).booleanValue();
                }
            } else {
                if (dqyqVar instanceof dqpm) {
                    dqpm dqpmVar = (dqpm) dqyqVar;
                    optionalOf = dqpmVar.c + (-1) != 2 ? Optional.of(Boolean.valueOf(!i(dqpmVar.b))) : Optional.of(Boolean.valueOf(i(dqpmVar.b)));
                }
                if (optionalOf.isPresent()) {
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqyq
    protected final boolean d(String str, ContentValues contentValues) {
        String str2 = this.e;
        String asString = contentValues.getAsString(this.f);
        if (TextUtils.equals(str, str2) && asString != null) {
            return this.c + (-1) != 2 ? h(asString) : !h(asString);
        }
        return false;
    }
}
