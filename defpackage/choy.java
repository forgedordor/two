package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ProfilesTable;
import j$.util.DesugarCollections;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class choy implements antr {
    public static final String a = new String();
    public final String b;
    private final ResolvedRecipient c;
    private final ProfilesTable.BindData d;
    private final eosc e;
    private final Optional f;
    private final fdjx g;
    private final fcsu h;
    private final Optional i;
    private final chpb j;
    private final chpc k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public choy(chpb chpbVar, chpc chpcVar, String str, ResolvedRecipient resolvedRecipient, ProfilesTable.BindData bindData, eosc eoscVar, Optional optional, fdjx fdjxVar, fcsu fcsuVar, Optional optional2) {
        this.j = chpbVar;
        this.k = chpcVar;
        this.b = str;
        this.c = resolvedRecipient;
        this.d = bindData;
        this.e = eoscVar;
        this.f = optional;
        this.g = fdjxVar;
        this.h = fcsuVar;
        this.i = optional2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.antr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        chow chowVar;
        String strH;
        String strC;
        String strB;
        String strB2;
        if (fcxyVar instanceof chow) {
            chowVar = (chow) fcxyVar;
            int i = chowVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chowVar.c = i - Integer.MIN_VALUE;
            } else {
                chowVar = new chow(this, fcxyVar);
            }
        }
        Object objC = chowVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chowVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            String str = this.b;
            if (str == null || str.length() == 0 || (strH = h()) == null || strH.length() == 0) {
                return antt.b;
            }
            if (c() && h() != null) {
                ProfilesTable.BindData bindData = this.d;
                String strC2 = bindData != null ? bindData.C() : null;
                if ((strC2 == null || strC2.length() == 0 || ((strB2 = bindData.B()) != null && strB2.length() != 0)) && (bindData == null || (strC = bindData.C()) == null || strC.length() == 0 || (strB = bindData.B()) == null || strB.length() == 0 || String.valueOf(bindData.C()).compareTo(String.valueOf(bindData.B())) <= 0)) {
                    chowVar.c = 1;
                    Optional optional = this.f;
                    if (optional.isEmpty() || str.length() == 0) {
                        objC = true;
                    } else {
                        chnt chntVar = (chnt) ((eygg) optional.get()).b();
                        chpn chpnVar = (chpn) chpo.a.createBuilder();
                        chpnVar.getClass();
                        chpp.c(str, chpnVar);
                        Object objB = this.h.b();
                        objB.getClass();
                        chpp.b(((Number) objB).longValue(), chpnVar);
                        objC = chntVar.c(chpp.a(chpnVar), chowVar);
                    }
                    if (objC == fcylVar) {
                        return fcylVar;
                    }
                }
            }
            return antt.d;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(objC);
        if (((Boolean) objC).booleanValue()) {
            return antt.c;
        }
        return antt.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v9, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00aa, code lost:
    
        if (r13 != r1) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c4, code lost:
    
        if (r13 == r1) goto L56;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.antr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(SelfIdentityId selfIdentityId, chnc chncVar, anyy anyyVar, evvp evvpVar, fcxy fcxyVar) throws Throwable {
        chox choxVar;
        evvp evvpVar2;
        int i;
        int i2;
        chpw chpwVarT;
        chpy chpyVar;
        int i3;
        if (fcxyVar instanceof chox) {
            choxVar = (chox) fcxyVar;
            int i4 = choxVar.e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                choxVar.e = i4 - Integer.MIN_VALUE;
            } else {
                choxVar = new chox(this, fcxyVar);
            }
        }
        Object objC = choxVar.c;
        fcyl fcylVar = fcyl.a;
        int i5 = choxVar.e;
        boolean z = false;
        if (i5 == 0) {
            fctl.b(objC);
            int iE = e(selfIdentityId);
            ProfilesTable.BindData bindData = this.d;
            if (bindData != null && (chpwVarT = bindData.t()) != null && (chpyVar = (chpy) DesugarCollections.unmodifiableMap(chpwVarT.b).get(selfIdentityId.b())) != null) {
                evvpVar2 = chpyVar.d;
                if (evvpVar2 == null) {
                    evvpVar2 = evvp.a;
                }
                if (evvpVar2 == null) {
                }
                evvp evvpVar3 = evxc.a;
                i = evxb.a(evvpVar, evvpVar2) <= 0 ? 1 : 0;
                if (iE != 5) {
                    if (i != 0) {
                        iE = 5;
                        i2 = 1;
                    }
                    return false;
                }
                i2 = i;
                if (iE != 3) {
                    if (anyyVar == null) {
                        eiju eijuVarB = this.c.E(2).b();
                        eijuVarB.getClass();
                        choxVar.a = selfIdentityId;
                        choxVar.f = chncVar;
                        choxVar.b = i2;
                        choxVar.e = 1;
                        objC = fdxs.c(eijuVarB, choxVar);
                    } else {
                        chnc chncVar2 = chncVar;
                        SelfIdentityId selfIdentityId2 = selfIdentityId;
                        i3 = i;
                        anyy anyyVar2 = anyyVar;
                        anyyVar2.getClass();
                        choxVar.a = null;
                        choxVar.f = null;
                        choxVar.b = i3;
                        choxVar.e = 2;
                        objC = d(selfIdentityId2, chncVar2, anyyVar2);
                    }
                    return fcylVar;
                }
                return false;
            }
            evvpVar2 = evvp.a;
            evvpVar2.getClass();
            evvp evvpVar32 = evxc.a;
            if (evxb.a(evvpVar, evvpVar2) <= 0) {
            }
            if (iE != 5) {
            }
            if (iE != 3) {
            }
            return false;
        }
        if (i5 != 1) {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = choxVar.b;
            fctl.b(objC);
            Optional optional = this.i;
            final antw antwVar = (antw) objC;
            final fdap fdapVar = new fdap() { // from class: chou
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    fcsu fcsuVar = (fcsu) obj;
                    fcsuVar.getClass();
                    chjq chjqVar = (chjq) fcsuVar.b();
                    antw antwVar2 = antwVar;
                    antwVar2.getClass();
                    ((ains) chjqVar.a.b()).e("Bugle.Profile.Recipient.Sharing.Ability.Count", antwVar2.g);
                    return fctx.a;
                }
            };
            optional.ifPresent(new Consumer() { // from class: chov
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    fdapVar.invoke(obj);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            if (antwVar == antw.b || antwVar == antw.f || (antwVar == antw.e && i3 != 0)) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
        int i6 = choxVar.b;
        chncVar = choxVar.f;
        Object obj = choxVar.a;
        fctl.b(objC);
        i = i6;
        selfIdentityId = obj;
        anyyVar = (anyy) objC;
        chnc chncVar22 = chncVar;
        SelfIdentityId selfIdentityId22 = selfIdentityId;
        i3 = i;
        anyy anyyVar22 = anyyVar;
        anyyVar22.getClass();
        choxVar.a = null;
        choxVar.f = null;
        choxVar.b = i3;
        choxVar.e = 2;
        objC = d(selfIdentityId22, chncVar22, anyyVar22);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.antr
    public final boolean c() {
        return this.j.b || this.k.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.antr
    public final Object d(SelfIdentityId selfIdentityId, chnc chncVar, anyy anyyVar) {
        ResolvedRecipient resolvedRecipient = this.c;
        int iE = e(selfIdentityId);
        if (resolvedRecipient.D() || resolvedRecipient.z() || resolvedRecipient.H().b() || iE == 3 || (chncVar == chnc.SHARE_TO_CONTACTS_ONLY && !resolvedRecipient.A())) {
            return antw.d;
        }
        if (!anyyVar.j() || !anyyVar.q() || !anyyVar.m()) {
            return antw.c;
        }
        int i = iE - 2;
        return i != 3 ? i != 4 ? antw.b : antw.f : antw.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.antr
    public final int e(SelfIdentityId selfIdentityId) {
        chpw chpwVarT;
        chpy chpyVar;
        selfIdentityId.getClass();
        ProfilesTable.BindData bindData = this.d;
        if (bindData != null && (chpwVarT = bindData.t()) != null && (chpyVar = (chpy) DesugarCollections.unmodifiableMap(chpwVarT.b).get(selfIdentityId.b())) != null) {
            int i = chpyVar.c;
            i = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? 0 : 6 : 5 : 4 : 3 : 2;
            if (i == 0) {
                return 1;
            }
        }
        return i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof choy)) {
            return false;
        }
        choy choyVar = (choy) obj;
        return fdbq.f(this.j, choyVar.j) && fdbq.f(this.k, choyVar.k) && fdbq.f(this.b, choyVar.b) && fdbq.f(this.c, choyVar.c) && fdbq.f(this.d, choyVar.d) && fdbq.f(this.e, choyVar.e) && fdbq.f(this.f, choyVar.f) && fdbq.f(this.g, choyVar.g) && fdbq.f(this.h, choyVar.h) && fdbq.f(this.i, choyVar.i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ants
    public final chpb f() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ants
    public final chpc g() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String h() {
        ProfilesTable.BindData bindData = this.d;
        if (bindData != null) {
            return bindData.A();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = (this.j.hashCode() * 31) + this.k.hashCode();
        String str = this.b;
        int iHashCode2 = ((((iHashCode * 31) + (str == null ? 0 : str.hashCode())) * 31) + this.c.hashCode()) * 31;
        ProfilesTable.BindData bindData = this.d;
        return ((((((((((iHashCode2 + (bindData != null ? bindData.hashCode() : 0)) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + this.h.hashCode()) * 31) + this.i.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "DefaultPeopleProfileV2(name=" + this.j + ", photo=" + this.k + ", personId=" + this.b + ", resolvedRecipient=" + this.c + ", profileBindData=" + this.d + ", lightweightExecutor=" + this.e + ", recipientsProfileCache=" + this.f + ", lightweightScope=" + this.g + ", forceRefreshProfileIntervalHours=" + this.h + ", profileEventMetricsLogger=" + this.i + ")";
    }
}
