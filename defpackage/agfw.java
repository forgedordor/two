package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agfw implements afyw {
    private final Context a;
    private final avbr b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agfw(Context context, avbr avbrVar) {
        avbrVar.getClass();
        this.a = context;
        this.b = avbrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: a(Lafzv;Lfcxy;)Ljava/lang/Object; */
    /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // defpackage.afyw
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(agfu agfuVar, fcxy fcxyVar) throws Throwable {
        agfv agfvVar;
        Rect rect;
        Object obj;
        String str;
        List list;
        avbr avbrVar;
        long j;
        long j2;
        alqm alqmVar;
        int i;
        avbr avbrVar2;
        long j3;
        long j4;
        alqm alqmVar2;
        int i2;
        if (fcxyVar instanceof agfv) {
            agfvVar = (agfv) fcxyVar;
            int i3 = agfvVar.j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                agfvVar.j = i3 - Integer.MIN_VALUE;
            } else {
                agfvVar = new agfv(this, fcxyVar);
            }
        }
        Object objB = agfvVar.h;
        fcyl fcylVar = fcyl.a;
        int i4 = agfvVar.j;
        if (i4 == 0) {
            fctl.b(objB);
            ResolvedRecipient resolvedRecipient = agfuVar.a;
            qxf qxfVarF = resolvedRecipient.f();
            xvc xvcVar = agfuVar.b;
            rect = new Rect(xvcVar.a, xvcVar.b, xvcVar.c, xvcVar.d);
            avbr avbrVar3 = this.b;
            obj = this.a;
            long jA = resolvedRecipient.a();
            str = qxfVarF.k;
            long jLongValue = qxfVarF.g.longValue();
            Uri uriB = resolvedRecipient.b();
            alqm alqmVarG = resolvedRecipient.g();
            antq antqVarJ = resolvedRecipient.j();
            if (antqVarJ == null) {
                list = null;
                avbrVar = avbrVar3;
                j = jA;
                j2 = jLongValue;
                alqmVar = alqmVarG;
                i = 5;
                Context context = (Context) obj;
                avbrVar.g(context, rect, j, str, j2, alqmVar, i, list);
                return fctx.a;
            }
            agfvVar.a = avbrVar3;
            agfvVar.b = obj;
            agfvVar.k = rect;
            agfvVar.l = str;
            agfvVar.c = uriB;
            agfvVar.d = alqmVarG;
            agfvVar.m = 5;
            agfvVar.e = jA;
            agfvVar.f = jLongValue;
            agfvVar.g = 0;
            agfvVar.j = 1;
            objB = antqVarJ.b(agfvVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
            avbrVar2 = avbrVar3;
            j3 = jA;
            j4 = jLongValue;
            alqmVar2 = alqmVarG;
            i2 = 5;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i5 = agfvVar.g;
            j4 = agfvVar.f;
            j3 = agfvVar.e;
            i2 = agfvVar.m;
            Object obj2 = agfvVar.d;
            Object obj3 = agfvVar.c;
            str = agfvVar.l;
            rect = agfvVar.k;
            obj = agfvVar.b;
            Object obj4 = agfvVar.a;
            fctl.b(objB);
            avbrVar2 = obj4;
            alqmVar2 = obj2;
        }
        list = (List) objB;
        i = i2;
        avbrVar = avbrVar2;
        j2 = j4;
        j = j3;
        alqmVar = alqmVar2;
        Context context2 = (Context) obj;
        avbrVar.g(context2, rect, j, str, j2, alqmVar, i, list);
        return fctx.a;
    }
}
