package defpackage;

import android.content.Context;
import android.net.Uri;
import com.google.android.apps.messaging.R;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cubj implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ cubl b;
    final /* synthetic */ alqm c;
    final /* synthetic */ cudx d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cubj(fdpm fdpmVar, cubl cublVar, alqm alqmVar, cudx cudxVar) {
        this.a = fdpmVar;
        this.b = cublVar;
        this.c = alqmVar;
        this.d = cudxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        cubi cubiVar;
        if (fcxyVar instanceof cubi) {
            cubiVar = (cubi) fcxyVar;
            int i = cubiVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cubiVar.b = i - Integer.MIN_VALUE;
            } else {
                cubiVar = new cubi(this, fcxyVar);
            }
        }
        Object obj2 = cubiVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cubiVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            int i3 = ((ctmo) obj).a;
            cubl cublVar = this.b;
            Context context = cublVar.b;
            Uri uriM = cpbr.m(context);
            uriM.getClass();
            dkrk dkrkVar = new dkrk(new dkpf(uriM, null, null, 0, null, 30), null, 0, 0, 0.0f, null, 62);
            alqm alqmVar = this.c;
            fcsu fcsuVar = cublVar.i;
            alqj alqjVarG = alqmVar.G(true);
            String strB = ((aqiu) fcsuVar.b()).a() ? cssf.b(alqjVarG.toString(), false) : alqjVarG.toString();
            String str = context.getString(R.string.phone_number_suggestion_prefix) + " " + strB;
            String strM = alqmVar.m(true);
            if (strM == null) {
                strM = ((alqk) alqmVar).o();
            }
            if (((aqiu) fcsuVar.b()).a()) {
                strM = cssf.b(strM, false);
                strM.getClass();
            }
            int i4 = i3 - 1;
            cuba cubaVar = new cuba(new ctzh("phone_number", new djym((dkri) dkrkVar, str, strM, i3 == 2 ? context.getString(R.string.contact_list_item_rich_tertiary_text) : null, false, (List) null, i4 != 0 ? i4 != 1 ? djyi.a : djyi.b : djyi.c, ((cuar) cublVar.c.b()).b(((chot) cublVar.d.b()).a(chpk.a), alqmVar, this.d), new djyo(cublVar.h.a()), 112)), 1);
            cubiVar.b = 1;
            if (fdpmVar.fO(cubaVar, cubiVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
        }
        return fctx.a;
    }
}
