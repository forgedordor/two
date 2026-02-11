package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
import j$.util.Optional;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dgvm {
    public final dhjt b;
    public final ebky c;
    public final fcsu d;
    public String[] e;
    public String[] f;
    public String g;
    public String h;
    public String i;
    private final dgvq k;
    private final dhfw l;
    private boolean m;
    private boolean n;
    private final boolean o;
    private final boolean p;
    private final ekgb q;
    public final CopyOnWriteArrayList a = new CopyOnWriteArrayList();
    private final String j = "false";

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dgvm(dgvq dgvqVar, fcsu fcsuVar, String str, ekgb ekgbVar, ebky ebkyVar, dhjt dhjtVar, boolean z, boolean z2) throws ebmn {
        this.k = dgvqVar;
        this.d = fcsuVar;
        this.l = new dhfw(dgvqVar.a.c());
        this.q = ekgbVar;
        this.b = dhjtVar;
        if (ebkyVar != null) {
            this.c = ebkyVar;
        } else {
            dfys dfysVar = dgvqVar.a;
            if (Objects.isNull(dfysVar.c())) {
                throw new ebmn("Null ImsConfiguration,");
            }
            String strE = dfysVar.e();
            if (Objects.isNull(strE)) {
                throw new ebmn("Null Public Identity in ImsModule.");
            }
            if (Objects.isNull(str)) {
                throw new ebmn("Null remote Uri. Can't create dialog path.");
            }
            eblf eblfVar = ((eblg) fcsuVar).a;
            if (eblfVar.v()) {
                throw new ebmn("Null SipStack. Can't create dialog path.");
            }
            this.c = new ebky(eblf.w(), 1, str, strE, str, eblfVar.q());
        }
        this.o = z;
        this.p = z2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void h(ebqs ebqsVar) {
        d(ebqsVar.y(), ebqsVar.A());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final ebqr a() throws XmlPullParserException, IllegalStateException, ebmn, IOException, IllegalArgumentException {
        String str;
        ekgb ekgbVar = this.q;
        if (ekgbVar.isEmpty()) {
            throw new ebmn("Can't create ImsReference - referList cannot be empty.");
        }
        eblf eblfVar = ((eblg) this.d).a;
        if (eblfVar.v()) {
            throw new ebmn("ImsStack is not initialized.");
        }
        if (dfpo.v() || this.o) {
            this.c.a();
        }
        dhjt dhjtVar = this.b;
        ebky ebkyVar = this.c;
        String str2 = (String) ekgbVar.get(0);
        String str3 = this.j;
        String[] strArr = this.e;
        dfys dfysVar = this.k.a;
        boolean z = this.p;
        boolean z2 = this.o;
        try {
            String str4 = ebkyVar.f;
            String str5 = ebkyVar.a;
            String str6 = ebkyVar.g;
            String str7 = ebkyVar.h;
            dhjt.m(str5, str6, str7);
            ebkr ebkrVar = dhjv.a;
            ebma ebmaVarD = ebkr.d(str4);
            ebno ebnoVarB = ebql.b(str5);
            ebnn ebnnVarA = ebql.a(ebkyVar.b, "REFER");
            eblv eblvVarB = ebkr.b(str6);
            ebpd ebpdVarA = ebkx.a(ebmaVarD, "REFER", ebnoVarB, ebnnVarA, ebql.f(eblvVarB, ebkyVar.d), ebql.i(ebkr.b(str7), ebkyVar.e), dhjv.q(eblfVar), dhjv.g());
            ArrayList arrayList = ebkyVar.j;
            if (arrayList != null) {
                dhjt.l(ebpdVarA, arrayList);
            }
            ebpdVarA.k(ebql.g("P-Preferred-Identity", eblvVarB.c()));
            ebpdVarA.k(dhjt.a(eblfVar, false, strArr));
            ebpdVarA.k(dhjv.f(dhjtVar.b.a()));
            ebpdVarA.k(dhjv.F());
            ebnk ebnkVar = new ebnk("Refer-To", ebkr.b(str2));
            if (dfpo.w()) {
                ebnkVar.a.e(z ? "BYE" : "INVITE");
            } else if (z) {
                ebnkVar.k("method", "BYE");
            }
            ebpdVarA.k(ebnkVar);
            if (!TextUtils.isEmpty(str3)) {
                ebpdVarA.k(ebql.g("Refer-Sub", str3));
                if ("false".equals(str3)) {
                    if (z2) {
                        ebpdVarA.k(ebql.g("Require", "norefersub"));
                        ebpdVarA.k(ebql.g("P-Preferred-Service", "urn:urn-7:3gpp-service.ims.icsi.oma.cpm.session.group"));
                    } else {
                        ebpdVarA.k(ebql.g("Supported", "norefersub"));
                    }
                } else if (z2) {
                    ebpdVarA.k(ebql.g("P-Preferred-Service", "urn:urn-7:3gpp-service.ims.icsi.oma.cpm.session.group"));
                }
            }
            Optional optional = eblfVar.e;
            if (optional.isPresent()) {
                dhjt.k(ebpdVarA, (String) optional.get());
                dhjt.i(ebpdVarA, "sec-agree");
                dhjt.j(ebpdVarA, "sec-agree");
            }
            ebqr ebqrVar = new ebqr(ebpdVarA);
            ekgb ekgbVar2 = this.q;
            if (ekgbVar2.size() > 1) {
                String string = UUID.randomUUID().toString();
                boolean z3 = this.p;
                dhno dhnoVar = new dhno();
                dhnn dhnnVar = new dhnn();
                dhnoVar.b().add(dhnnVar);
                Iterator<E> it = ekgbVar2.iterator();
                while (it.hasNext()) {
                    eblv eblvVarB2 = ebkr.b((String) it.next());
                    if (z3) {
                        eblvVarB2.e("BYE");
                    } else if (dfpo.w()) {
                        eblvVarB2.e("INVITE");
                    }
                    dhnl dhnlVar = new dhnl(eblvVarB2.c());
                    dhnlVar.f = dhni.TO;
                    dhnnVar.b.add(dhnlVar);
                }
                byte[] bArrE = dhno.e(dhnoVar);
                ebqrVar.a.n(bArrE);
                ebqrVar.u(ebql.g(ffho.c, "recipient-list"));
                ebqrVar.u(ebql.d("application", "resource-lists+xml"));
                ebqrVar.u(ebql.c(bArrE.length));
                if (ejwk.c(string)) {
                    throw new IllegalArgumentException("Content-ID value is null or empty");
                }
                ebqrVar.u(new ebnt(string));
                ebqrVar.u(ebql.g("Refer-To", String.format("<cid:%s>", string)));
                ebqrVar.u(ebql.g("Require", ebqrVar.v("Require") ? String.valueOf(ebqrVar.j("Require")).concat(",multiple-refer") : "multiple-refer"));
            }
            ebqrVar.q(new ebnk("Referred-By", ebkr.b(this.k.a.e())));
            String str8 = this.g;
            if (str8 != null) {
                ebqrVar.s("Contribution-ID", str8);
            }
            if (this.o && (str = this.h) != null) {
                ebqrVar.s("Conversation-ID", str);
            }
            String[] strArr2 = this.f;
            if (strArr2 != null) {
                dhjv.t(ebqrVar, strArr2, false, false);
            }
            if (!TextUtils.isEmpty(this.i)) {
                ebqrVar.s("Subject", this.i);
            }
            return ebqrVar;
        } catch (Exception e) {
            dhja.i(e, "Can't create SIP message", new Object[0]);
            throw new ebmn("Can't create SIP REFER message");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(dgvo dgvoVar) {
        this.a.add(dgvoVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void c(dgvn dgvnVar) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((dgvo) it.next()).c(this, dgvnVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void d(int i, String str) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((dgvo) it.next()).d(this, i, str);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(dgvo dgvoVar) {
        this.a.remove(dgvoVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(ebqr ebqrVar) {
        try {
            eblm eblmVarL = ((eblg) this.d).a.l(ebqrVar);
            eblmVarL.h(15);
            if (!eblmVarL.g()) {
                d(408, "timeout");
                return;
            }
            int iA = eblmVarL.a();
            ebqs ebqsVarB = eblmVarL.b();
            if (ebqsVarB == null) {
                dhja.g("SIP response is null.", new Object[0]);
                throw new ebmn("SIP response is null.");
            }
            if (iA != 200 && iA != 202) {
                if (iA == 403) {
                    if (this.m) {
                        h(ebqsVarB);
                        return;
                    } else {
                        this.m = true;
                        return;
                    }
                }
                if (iA != 407) {
                    h(ebqsVarB);
                    return;
                }
                if (this.n) {
                    h(ebqsVarB);
                    return;
                }
                this.n = true;
                try {
                    dhja.k("407 response received", new Object[0]);
                    String strL = ebqsVarB.l();
                    if (strL == null) {
                        strL = "";
                    }
                    ebky ebkyVar = this.c;
                    ebkyVar.e = dhjv.i(strL);
                    dhfw dhfwVar = this.l;
                    dhfwVar.a(ebqsVarB);
                    ebkyVar.a();
                    dhja.k("Send second REFER", new Object[0]);
                    ebqr ebqrVarA = a();
                    dhfwVar.b(ebqrVarA);
                    ebos ebosVar = ebqrVarA.y().f;
                    if (ebosVar == null) {
                        throw new IllegalStateException("To header is null.");
                    }
                    ebosVar.e();
                    f(ebqrVarA);
                    return;
                } catch (Exception e) {
                    dhja.i(e, "Reference failed", new Object[0]);
                    c(new dgvn(e));
                    return;
                }
            }
            dgvq dgvqVar = this.k;
            dhja.c("Add reference %s", this);
            dgvqVar.b.add(this);
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((dgvo) it.next()).a(this);
            }
        } catch (Exception e2) {
            dhja.i(e2, "Error while referring: %s", e2.getMessage());
            c(new dgvn("Error while rejecting refer: ".concat(String.valueOf(e2.getMessage())), e2));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g() {
        ((dgvl) dfds.a(dgvl.class)).s().submit(new dgvk(this));
    }
}
