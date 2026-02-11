package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.MediaStore;
import com.google.android.apps.messaging.videotrimmer.FileInfoResult;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aggm implements afyy {
    private final Context a;
    private final agax b;
    private final abvt c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aggm(Context context, agax agaxVar, abvt abvtVar) {
        context.getClass();
        abvtVar.getClass();
        this.a = context;
        this.b = agaxVar;
        this.c = abvtVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(aggj aggjVar, fcxy fcxyVar) throws Throwable {
        aggk aggkVar;
        if (fcxyVar instanceof aggk) {
            aggkVar = (aggk) fcxyVar;
            int i = aggkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aggkVar.c = i - Integer.MIN_VALUE;
            } else {
                aggkVar = new aggk(this, fcxyVar);
            }
        }
        Object objC = aggkVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aggkVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarA = ((daot) this.c.a().get()).a(this.a, aggjVar.a);
            eijuVarA.getClass();
            aggkVar.d = aggjVar;
            aggkVar.c = 1;
            objC = fdxs.c(eijuVarA, aggkVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aggjVar = aggkVar.d;
            fctl.b(objC);
        }
        FileInfoResult fileInfoResult = (FileInfoResult) objC;
        return daoq.a(Uri.parse(fileInfoResult != null ? fileInfoResult.a : null), aggjVar.b, aggjVar.c, aggjVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b(Lafzx;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0067, code lost:
    
        if (r9 != r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.afyy
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(aggj aggjVar, fcxy fcxyVar) throws Throwable {
        aggl agglVar;
        agax agaxVar;
        aeo aeoVar;
        String str;
        if (fcxyVar instanceof aggl) {
            agglVar = (aggl) fcxyVar;
            int i = agglVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                agglVar.c = i - Integer.MIN_VALUE;
            } else {
                agglVar = new aggl(this, fcxyVar);
            }
        }
        Object objA = agglVar.a;
        Object obj = fcyl.a;
        int i2 = agglVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            agax agaxVar2 = this.b;
            aeo aeoVar2 = new aeo();
            agglVar.d = agaxVar2;
            agglVar.e = "VideoTrimmer";
            agglVar.f = aeoVar2;
            agglVar.c = 1;
            Object objA2 = a(aggjVar, agglVar);
            if (objA2 != obj) {
                agaxVar = agaxVar2;
                objA = objA2;
                aeoVar = aeoVar2;
                str = "VideoTrimmer";
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            adh adhVar = (adh) objA;
            if (adhVar.a != -1) {
                return null;
            }
            Intent intent = adhVar.b;
            return daos.a(intent != null ? intent.getData() : null, MediaStore.Video.Media.EXTERNAL_CONTENT_URI);
        }
        aeoVar = agglVar.f;
        str = agglVar.e;
        agaxVar = agglVar.d;
        fctl.b(objA);
        agglVar.d = null;
        agglVar.e = null;
        agglVar.f = null;
        agglVar.c = 2;
        objA = agaxVar.a(str, aeoVar, objA, null, agglVar);
    }
}
