package defpackage;

import j$.time.LocalDate;
import j$.time.MonthDay;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class aglu extends fcyv {
    Object a;
    int b;
    int c;
    /* synthetic */ Object d;
    final /* synthetic */ aglv e;
    int f;
    LocalDate g;
    MonthDay h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aglu(aglv aglvVar, fcxy fcxyVar) {
        super(fcxyVar);
        this.e = aglvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a(this);
    }
}
