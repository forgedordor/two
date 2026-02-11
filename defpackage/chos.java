package defpackage;

import android.content.ContentValues;
import j$.time.Instant;
import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chos implements antq {
    public final Instant a;
    public final boolean b;
    public final fctc c;
    public final cqsx d;
    public final long e;
    public final long f;
    public final chpb g;
    public chpc h;
    private final boolean i;
    private final fcsu j;
    private final fcyh k;
    private final fctc l = fctd.a(new fdae() { // from class: chon
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            return (alqm) this.a.c.a();
        }
    });

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chos(chpb chpbVar, chpc chpcVar, Instant instant, boolean z, boolean z2, fctc fctcVar, fcsu fcsuVar, cqsx cqsxVar, fcyh fcyhVar, long j, long j2) {
        this.g = chpbVar;
        this.h = chpcVar;
        this.a = instant;
        this.i = z;
        this.b = z2;
        this.c = fctcVar;
        this.j = fcsuVar;
        this.d = cqsxVar;
        this.k = fcyhVar;
        this.e = j;
        this.f = j2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.antq
    public final Instant a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.antq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        chor chorVar;
        ContentValues contentValues;
        ArrayList arrayList;
        String str;
        if (fcxyVar instanceof chor) {
            chorVar = (chor) fcxyVar;
            int i = chorVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                chorVar.d = i - Integer.MIN_VALUE;
            } else {
                chorVar = new chor(this, fcxyVar);
            }
        }
        Object obj = chorVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = chorVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            ArrayList arrayList2 = new ArrayList();
            chpb chpbVar = this.g;
            String str2 = chpbVar.c;
            if (str2 == null || fdgn.H(str2) || (str = chpbVar.d) == null || fdgn.H(str)) {
                String str3 = chpbVar.e;
                if (str3 == null || fdgn.H(str3)) {
                    contentValues = null;
                } else {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("mimetype", "vnd.android.cursor.item/name");
                    contentValues2.put("data2", str3);
                    contentValues = contentValues2;
                }
            } else {
                contentValues = new ContentValues();
                contentValues.put("mimetype", "vnd.android.cursor.item/name");
                contentValues.put("data2", str2);
                contentValues.put("data3", str);
            }
            if (contentValues != null) {
                arrayList2.add(contentValues);
            }
            fcyh fcyhVarA = eicg.a(this.k);
            choq choqVar = new choq(null, this);
            chorVar.a = arrayList2;
            chorVar.d = 1;
            Object objA = fdin.a(fcyhVarA, choqVar, chorVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
            arrayList = arrayList2;
            obj = objA;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = chorVar.a;
            fctl.b(obj);
            arrayList = obj2;
        }
        byte[] bArr = (byte[]) obj;
        if (bArr != null) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("mimetype", "vnd.android.cursor.item/photo");
            contentValues3.put("data15", bArr);
            arrayList.add(contentValues3);
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.antq
    public final boolean c() {
        return this.i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.antq
    public final void d() {
        chpb chpbVar;
        String str;
        if (this.h.a != null || (str = (chpbVar = this.g).e) == null || str.length() == 0) {
            return;
        }
        this.h = new chpc(((cpbn) this.j.b()).d(str, (alqm) this.l.a(), null), chpbVar.a, false, 4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ants
    public final chpb f() {
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ants
    public final chpc g() {
        return this.h;
    }
}
