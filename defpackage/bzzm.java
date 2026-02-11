package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.Objects;
import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzzm implements bzze {
    public static final brzi[] a;
    public final fcsu b;
    private final fcsu c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        brzh brzhVar = ParticipantsTable.c;
        a = new brzi[]{brzhVar.a, brzhVar.h, brzhVar.f, brzhVar.g, brzhVar.n, brzhVar.m, brzhVar.E, brzhVar.M, brzhVar.G, brzhVar.H, brzhVar.v, brzhVar.C, brzhVar.D, brzhVar.d};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzzm(fcsu fcsuVar, fcsu fcsuVar2) {
        this.c = fcsuVar;
        this.b = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String b(ParticipantsTable.BindData bindData) {
        return "dest_" + bindData.T() + "_subId_" + bindData.r();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0120  */
    @Override // defpackage.bzze
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(ParticipantsTable.BindData bindData, ParticipantsTable.BindData bindData2) {
        boolean z;
        boolean zE;
        String strR = bindData2.R();
        String strO = bindData.O();
        String strT = bindData.T();
        String strV = bindData.V();
        String strP = bindData.P();
        String strQ = bindData.Q();
        String strU = bindData.U();
        byte[] bArrAc = bindData.ac();
        String strL = bindData.L();
        int iO = bindData.o();
        boolean zAa = bindData.aa();
        boolean zX = bindData.X();
        bsbs bsbsVarF = ParticipantsTable.f();
        bsbsVarF.ap("overwriteWithCmsParticipant");
        if (Objects.equals(strO, bindData2.O())) {
            z = false;
        } else {
            bsbsVarF.r(strO);
            z = true;
        }
        if (!Objects.equals(strT, bindData2.T())) {
            bsbsVarF.H(strT);
            z = true;
        }
        if (!Objects.equals(strV, bindData2.V())) {
            bsbsVarF.N(strV);
            z = true;
        }
        if (!Objects.equals(strP, bindData2.P())) {
            bsbsVarF.t(strP);
            z = true;
        }
        if (!Objects.equals(strQ, bindData2.Q())) {
            bsbsVarF.v(strQ);
            z = true;
        }
        if (!Objects.equals(strL, bindData2.L())) {
            bsbsVarF.g(strL);
            z = true;
        }
        if (!Objects.equals(strU, bindData2.U())) {
            bsbsVarF.K(strU);
            z = true;
        }
        if (!Arrays.equals(bArrAc, bindData2.ac())) {
            bsbsVarF.L(bArrAc);
            z = true;
        }
        if (zX != bindData2.X()) {
            bsbsVarF.f(zX);
            z = true;
        }
        if (zAa != bindData2.aa()) {
            bsbsVarF.z(zAa);
            z = true;
        }
        if (iO != bindData2.o()) {
            bsbsVarF.A(iO);
            z = true;
        }
        cpyi cpyiVarH = bindData2.H();
        cpyi cpyiVar = cpyi.MERGED_FROM_CMS;
        if (cpyiVarH != cpyiVar) {
            bsbsVarF.i(cpyiVar);
        } else if (!z) {
            return;
        }
        if (((Boolean) ((cczi) bbcb.b.get()).e()).booleanValue()) {
            bbce bbceVar = (bbce) this.c.b();
            bsbx bsbxVar = new bsbx();
            bsbxVar.k(strR);
            bsbsVarF.af(new bsbt(bsbxVar));
            zE = bbceVar.b(bsbsVarF, bbcx.j) != 0;
        } else if (((Boolean) ((cczi) bbcb.a.get()).e()).booleanValue()) {
            bbce bbceVar2 = (bbce) this.c.b();
            bsbx bsbxVar2 = new bsbx();
            bsbxVar2.k(strR);
            bsbsVarF.af(new bsbt(bsbxVar2));
            if (bbceVar2.a(bsbsVarF.b()) != 0) {
            }
        } else {
            zE = bsbsVarF.e(strR);
        }
        if (!zE) {
            throw new bzzl(String.format("Participant BugleDb update failed, participant id = %s. cms_id = %s", strR, strL));
        }
    }
}
