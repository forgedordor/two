package defpackage;

import com.android.vcard.VCardConfig;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cipl {
    private final aimb a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cipl(aimb aimbVar) {
        aimbVar.getClass();
        this.a = aimbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(encs encsVar) {
        ailn ailnVarA = this.a.a();
        ellg ellgVar = (ellg) ellh.a.createBuilder();
        ellgVar.getClass();
        elgr.g(ellf.MMS_MERGING_EVENT, ellgVar);
        ellgVar.copyOnWrite();
        ellh ellhVar = (ellh) ellgVar.instance;
        ellhVar.cp = encsVar;
        ellhVar.h |= VCardConfig.FLAG_APPEND_TYPE_PARAM;
        ailnVarA.j((ellg) elgr.a(ellgVar).toBuilder(), aioj.LOG_SPEC_MMS_MERGING_EVENT);
    }

    /* JADX DEBUG: Class process forced to load method for inline: enuv.a(enco):encs */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        enco encoVar = (enco) encs.a.createBuilder();
        encoVar.getClass();
        enuv.b(2, encoVar);
        a(enuv.a(encoVar));
    }
}
