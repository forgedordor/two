package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoData;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class asof {
    public static final cqce a = cqce.g("Bugle", "RbmBusinessInfoUpdateHelper");
    public static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/business/RbmBusinessInfoUpdateHelper");
    public final ContentResolver c;
    final fcsu d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    public final fcsu i;
    public final fcsu j;
    private final fcsu k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public asof(Context context, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8) {
        this.c = context.getContentResolver();
        this.d = fcsuVar;
        this.e = fcsuVar2;
        this.f = fcsuVar3;
        this.g = fcsuVar4;
        this.k = fcsuVar5;
        this.h = fcsuVar6;
        this.i = fcsuVar7;
        this.j = fcsuVar8;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(String str, String str2) {
        cqbd cqbdVarE = a.e();
        cqbdVarE.I(str2);
        cqbdVarE.A("botId", str);
        cqbdVarE.r();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(String str, Iterable iterable, String str2) {
        ((ajhd) this.e.b()).al(11, str);
        cqbd cqbdVarB = a.b();
        cqbdVarB.I(str2);
        cqbdVarB.A("botId", str);
        cqbdVarB.N("canonical address", iterable);
        cqbdVarB.r();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v6, resolved type: V */
    /* JADX DEBUG: Multi-variable search result rejected for r8v8, resolved type: V */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0005  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(String str, String str2, BusinessInfoData businessInfoData, eyga eygaVar) {
        ParticipantsTable.BindData bindDataA;
        String logoImageLocalUri;
        String str3;
        if (businessInfoData != null) {
            bindDataA = bbbd.a(str2, businessInfoData.getName(), businessInfoData.getColor());
        } else if (eygaVar == null) {
            str3 = null;
            bindDataA = bbbd.a(str2, str3, null);
        } else {
            eyge eygeVar = eyge.a;
            evub evubVar = eygaVar.b;
            if (evubVar.containsKey("urn:rcs:google:")) {
                eygeVar = (eyge) evubVar.get("urn:rcs:google:");
            }
            evub evubVar2 = eygeVar.b;
            if (evubVar2.containsKey("Agent-Name")) {
                str3 = (String) evubVar2.get("Agent-Name");
            }
            bindDataA = bbbd.a(str2, str3, null);
        }
        bsbs bsbsVarF = ParticipantsTable.f();
        bsbsVarF.ap("updateParticipantAndConversations");
        bsbsVarF.r(bindDataA.O());
        bsbsVarF.s(bindDataA.n());
        bsbsVarF.j(bindDataA.k());
        bsbsVarF.k(bindDataA.m());
        if (businessInfoData != null && (logoImageLocalUri = businessInfoData.getLogoImageLocalUri()) != null) {
            bsbsVarF.M(Uri.parse(logoImageLocalUri));
        }
        boolean zE = bsbsVarF.e(str);
        cqbd cqbdVarC = a.c();
        cqbdVarC.B("participant updated", zE);
        cqbdVarC.r();
        if (zE) {
            ((bakt) this.k.b()).R(str);
        }
        return zE;
    }
}
