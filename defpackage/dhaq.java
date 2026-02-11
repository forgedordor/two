package defpackage;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.ims.provisioning.config.InstantMessageConfiguration;
import j$.util.Objects;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhaq extends dhat {
    public final boolean Y;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhaq(Context context, dgzu dgzuVar, fcsu fcsuVar, ebqr ebqrVar, ebja ebjaVar, dhgr dhgrVar, dfcg dfcgVar, dhjt dhjtVar, InstantMessageConfiguration instantMessageConfiguration, dgzb dgzbVar, deza dezaVar) throws ebmn {
        super(context, dgzuVar, fcsuVar, ebqrVar, ebjaVar, dhgrVar, dfcgVar, dhjtVar, instantMessageConfiguration, dezaVar);
        String strJ = ebqrVar.j("Referred-By");
        if (strJ != null) {
            ae(strJ, ((eblg) fcsuVar).a);
        }
        ebma ebmaVarB = dhjv.b(ebqrVar, this.m);
        ebmaVarB.getClass();
        String string = ebmaVarB.toString();
        boolean zEqualsIgnoreCase = false;
        if (!TextUtils.isEmpty(string)) {
            String strK = dhjv.k(string, this.m);
            if (!TextUtils.isEmpty(strK)) {
                dhja.c("Remote Uri: %s, user ID: %s", dhja.a(string), dhja.a(strK));
                zEqualsIgnoreCase = strK.equalsIgnoreCase("rcse-standfw");
            }
        }
        this.Y = zEqualsIgnoreCase;
        ebqo ebqoVarC = ebqrVar.c("application/sdp");
        if (Objects.isNull(ebqoVarC)) {
            throw new ebmn("Invalid request: SDP missing");
        }
        String strB = ebqoVarC.b();
        if (Objects.isNull(strB)) {
            throw new ebmn("Invalid request: SDP missing");
        }
        this.w = strB.contains("TCP/TLS/MSRP");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhat, defpackage.dgwe
    protected final String A() {
        return "StoreAndForwardSession";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a2 A[LOOP:0: B:21:0x0070->B:35:0x00a2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00a0 A[SYNTHETIC] */
    @Override // defpackage.dhat, defpackage.dgwe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final ebqo[] ak() throws dgwr, IOException {
        ebke ebkeVar;
        ebqo ebqoVarG = this.l.g();
        if (Objects.isNull(ebqoVarG)) {
            throw new dgwr("Remote SDP missing");
        }
        String strB = ebqoVarG.b();
        if (Objects.isNull(strB)) {
            throw new dgwr("Remote SDP missing");
        }
        try {
            ebkn ebknVarB = ebkk.b(strB);
            ebkd ebkdVar = (ebkd) ebknVarB.c.get(0);
            ebkb ebkbVarA = ebkdVar.a("fingerprint");
            if (ebkbVarA != null) {
                this.aa = ebkbVarA.b;
            }
            ebkb ebkbVarA2 = ebkdVar.a("path");
            if (Objects.isNull(ebkbVarA2)) {
                throw new dgwr("Remote SDP missing path attribute");
            }
            String str = ebkbVarA2.b;
            if (Objects.isNull(str)) {
                throw new dgwr("Remote SDP missing path attribute");
            }
            this.Z = str;
            this.ab = ebknVarB.d() ? ebknVarB.h.a : ebkdVar.c.a;
            this.ac = ebkdVar.a;
            this.ad = ebji.g(ebkdVar);
            List list = ebkdVar.e;
            ebke ebkeVar2 = ebke.UNKNOWN;
            ebke ebkeVar3 = null;
            if (list.size() > 0) {
                int i = 0;
                while (true) {
                    if (i >= list.size()) {
                        break;
                    }
                    String str2 = ((ebkb) list.get(i)).a;
                    if (TextUtils.isEmpty(str2)) {
                        ebkeVar = null;
                        if (ebkeVar == null) {
                            ebkeVar3 = ebkeVar;
                            break;
                        }
                        i++;
                    } else {
                        ebke[] ebkeVarArrValues = ebke.values();
                        for (int i2 = 0; i2 < ebkeVarArrValues.length; i2++) {
                            if (ebkeVarArrValues[i2].f.equals(str2)) {
                                ebkeVar = ebkeVarArrValues[i2];
                                break;
                            }
                        }
                        ebkeVar = null;
                        if (ebkeVar == null) {
                        }
                    }
                }
            }
            if (Objects.isNull(ebkeVar3)) {
                throw new dgwr("Remote SDP missing media direction attribute");
            }
            ebkb ebkbVar = ebkeVar3.ordinal() != 2 ? ebke.SEND_RECEIVE.g : ebke.RECEIVE_ONLY.g;
            if (this.ad.equals("passive")) {
                this.ae = ay(this.Z, this);
            }
            try {
                boolean zEquals = "active".equals(this.ad);
                ebkn ebknVar = new ebkn();
                ebknVar.c(ebkq.a);
                ebkd ebkdVarAz = az(zEquals);
                ebkdVarAz.e(new ebkb("accept-types", aC()));
                ebkdVarAz.e(new ebkb("accept-wrapped-types", aD()));
                ebkdVarAz.e(new ebkb("connection", "new"));
                ebkdVarAz.e(new ebkb("setup", this.ad));
                ebkdVarAz.e(ebkbVar);
                ebknVar.a(ebkdVarAz);
                return new ebqo[]{new ebqo(ebknVar.f(), "application/sdp")};
            } catch (IllegalStateException e) {
                throw new dgwr("SIP body parts cannot be build", e);
            }
        } catch (ebki e2) {
            throw new dgwr(e2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhat, defpackage.dgwe
    public final String[] al() {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (ai()) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add("urn%3Aurn-7%3A3gpp-service.ims.icsi.oma.cpm.session");
            arrayList2 = arrayList3;
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            arrayList.add("+g.oma.sip-im");
            arrayList2 = null;
        }
        return dhjv.D(arrayList, null, arrayList2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgzn
    public final boolean bg() {
        if (this.Y) {
            return false;
        }
        return super.bg();
    }
}
