package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csps implements csoc {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/spam/system/bugle/BugleParticipantWrapper");
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    public final ParticipantsTable.BindData e;
    public final alqm f;
    public final eofj g;
    public final boolean h;
    public final csdn i;
    public final boolean j;
    public final boolean k;
    private final dqsn l;
    private final fdjx m;
    private final cspo n;
    private final fdkf o;
    private final String p;
    private final String q;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public csps(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, dqsn dqsnVar, fdjx fdjxVar, ParticipantsTable.BindData bindData) {
        eofj eofjVar;
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        dqsnVar.getClass();
        fdjxVar.getClass();
        this.b = fcsuVar3;
        this.c = fcsuVar4;
        this.d = fcsuVar5;
        this.l = dqsnVar;
        this.m = fdjxVar;
        this.e = bindData;
        String strR = bindData.R();
        strR.getClass();
        this.n = new cspo(strR);
        alqm alqmVarQ = ((alrj) fcsuVar.b()).q(bindData);
        this.f = alqmVarQ;
        ekgb ekgbVarA = ((aixq) fcsuVar2.b()).a(ekgb.r(alqmVarQ));
        ekgbVarA.getClass();
        Object objX = fcva.X(ekgbVarA);
        objX.getClass();
        int iOrdinal = ((elns) objX).ordinal();
        if (iOrdinal != 16) {
            switch (iOrdinal) {
                case 2:
                case 6:
                case 9:
                case 10:
                    eofjVar = eofj.SHORT_CODE;
                    break;
                case 3:
                    eofjVar = eofj.EMAIL;
                    break;
                case 4:
                case 11:
                case 12:
                case 13:
                    eofjVar = eofj.LONG_CODE;
                    break;
                case 5:
                    eofjVar = eofj.BOT;
                    break;
                case 7:
                case 8:
                    eofjVar = eofj.ALPHA_CODE;
                    break;
                default:
                    eofjVar = eofj.UNKNOWN_DESTINATION_TYPE;
                    break;
            }
        }
        this.g = eofjVar;
        this.o = eicj.c(fdjxVar, new cspr(this, alqmVarQ, null));
        this.h = bindData.aa();
        this.i = csdm.a(bindData.o());
        this.j = bindData.X();
        this.k = bbca.r(bindData);
        csod csodVar = csod.a;
        String strB = csod.b(alqmVarQ);
        if (strB == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.p = strB;
        String strA = csodVar.a(alqmVarQ);
        this.q = strA;
        if (fdgn.H(strB)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (strA != null && fdgn.H(strA)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csoc
    public final alqm a() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csoc
    public final csdn b() {
        return this.i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csoc
    public final csob c() {
        ParticipantsTable.BindData bindDataB = ((bbca) this.b.b()).b(this.e.R());
        if (bindDataB == null) {
            return null;
        }
        return new csob(bindDataB.aa(), csdm.a(bindDataB.o()), bindDataB.X());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csoc
    public final eofj d() {
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csoc
    public final String e() {
        return this.q;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csoc
    public final String f() {
        return this.p;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csoc
    public final fdkf g() {
        return this.o;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csoc
    public final boolean h() {
        return this.j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csoc
    public final boolean i() {
        return this.k;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csoc
    public final boolean j() {
        return !this.h && this.i.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csoc
    public final boolean k() {
        return this.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csoc
    public final /* synthetic */ cspo l() {
        return this.n;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csoc
    public final void m() {
        ecem.b();
        Object objC = this.l.c("SpamDatabaseOperations#updateParticipantIsSpam", new ejxr() { // from class: cspp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                csps cspsVar = this.a;
                csob csobVarC = cspsVar.c();
                if (csobVarC == null || csobVarC.b.e()) {
                    return false;
                }
                bsbs bsbsVarF = ParticipantsTable.f();
                bsbsVarF.ap("markParticipantAsAllowlisted");
                bsbsVarF.A(new csdn().a());
                bsbsVarF.z(false);
                return Boolean.valueOf(bsbsVarF.e(cspsVar.e.R()));
            }
        });
        objC.getClass();
        ((Boolean) objC).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csoc
    public final void n(final csdl csdlVar, final boolean z) {
        ecem.b();
        Object objC = this.l.c("SpamDatabaseOperations#updateParticipantIsSpam", new ejxr() { // from class: cspq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                csps cspsVar = this.a;
                csob csobVarC = cspsVar.c();
                if (csobVarC == null) {
                    return false;
                }
                boolean z2 = z;
                csdl csdlVar2 = csdlVar;
                csdn csdnVar = csobVarC.b;
                csdn csdnVarB = csdnVar.b(csdlVar2, z2);
                boolean zF = fdbq.f(csdnVar, csdnVarB);
                boolean z3 = csobVarC.a;
                if (zF && z2 == z3) {
                    return true;
                }
                bsbs bsbsVarF = ParticipantsTable.f();
                bsbsVarF.ap("updateParticipantIsSpam");
                bsbsVarF.al();
                bsbsVarF.A(csdnVarB.a());
                if (csdnVar.c(csdlVar2, z2)) {
                    bsbsVarF.z(z2);
                }
                ParticipantsTable.BindData bindData = cspsVar.e;
                boolean zE = bsbsVarF.e(bindData.R());
                ((bbca) cspsVar.b.b()).p(zE ? 1 : 0, true != zE ? "Failed to update participants' spam status." : "Successfully updated participants' spam status.");
                if (zE) {
                    ((bakt) cspsVar.c.b()).R(bindData.R());
                    ekrw ekrwVarH = csps.a.h();
                    ekrwVarH.X(eksq.a, "BugleSpam");
                    ekrd ekrdVar = (ekrd) ekrwVarH;
                    ekrdVar.X(new ekrz("oldState", Boolean.class, false, false), Boolean.valueOf(z3));
                    ekrdVar.X(new ekrz("oldSources", csdn.class, false, false), csdnVar);
                    ekrdVar.X(new ekrz("newState", Boolean.class, false, false), Boolean.valueOf(z2));
                    ekrdVar.X(new ekrz("newSources", csdn.class, false, false), csdnVarB);
                    ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/util/spam/system/bugle/BugleParticipantWrapper", "updateParticipantIsSpam$lambda$0", 182, "BugleParticipantWrapper.kt")).q("BuglerSpamDatabaseOperations: updated spam state.");
                }
                return Boolean.valueOf(zE);
            }
        });
        objC.getClass();
        ((Boolean) objC).booleanValue();
    }
}
