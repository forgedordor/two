package defpackage;

import j$.time.Instant;
import j$.util.DesugarCollections;
import j$.util.Optional;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eqfg implements eqfk {
    private static final Set a = fcwm.d(felm.PHONE_NUMBER, felm.GAIA_ID);
    private final eqfa b;
    private final eqei c;
    private final boolean d;
    private final eqfv e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eqfg(eqfa eqfaVar, eqei eqeiVar, boolean z, eqfv eqfvVar) {
        eqeiVar.getClass();
        this.b = eqfaVar;
        this.c = eqeiVar;
        this.d = z;
        this.e = eqfvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object d(ezrp ezrpVar, ezol ezolVar, Instant instant, int i, eqfu eqfuVar, fcxy fcxyVar) throws eqfm {
        String str;
        String str2;
        if (ezrpVar.e.size() == 0) {
            throw new eqfm(i, "Received notification for creation of an empty group.");
        }
        ejvj ejvjVarFH = new eqgq().fH();
        felk felkVarB = felk.b(ezrpVar.f);
        if (felkVarB == null) {
            felkVarB = felk.UNRECOGNIZED;
        }
        Object objFM = ejvjVarFH.fM(felkVarB);
        objFM.getClass();
        eqef eqefVar = (eqef) objFM;
        eqdc eqdcVar = new eqdc();
        ezol ezolVar2 = ezrpVar.c;
        if (ezolVar2 == null) {
            ezolVar2 = ezol.a;
        }
        ezolVar2.getClass();
        eqdcVar.c(ezolVar2);
        try {
            URI uriCreate = URI.create(ezrpVar.g);
            uriCreate.getClass();
            eqdcVar.b(uriCreate);
        } catch (IllegalArgumentException unused) {
            eqej eqejVarD = new eqeg().d();
            ((eqeg) eqejVarD).a = "Failed to parse group conference URI.";
            cmyu.a(eqejVarD.a());
        }
        ezoz ezozVarA = eyms.a(ezrpVar);
        if (ezozVarA == null || (str = ezozVarA.b) == null) {
            str = "";
        }
        String str3 = str;
        ezoz ezozVarA2 = eyms.a(ezrpVar);
        eqdp eqdpVar = (ezozVarA2 == null || (str2 = ezozVarA2.c) == null) ? eqdp.a : new eqdp(str2);
        ezoz ezozVar = ezrpVar.d;
        if (ezozVar == null) {
            ezozVar = ezoz.a;
        }
        ezozVar.getClass();
        String str4 = ezozVar.e;
        str4.getClass();
        eqdw eqdwVarA = eqdt.a(str4);
        ezoz ezozVar2 = ezrpVar.d;
        if (ezozVar2 == null) {
            ezozVar2 = ezoz.a;
        }
        Map mapUnmodifiableMap = DesugarCollections.unmodifiableMap(ezozVar2.g);
        mapUnmodifiableMap.getClass();
        eqed eqedVar = new eqed(str3, eqefVar, mapUnmodifiableMap, eqdpVar, eqdwVarA);
        ezse ezseVar = ezrpVar.h;
        if (ezseVar == null) {
            ezseVar = ezse.a;
        }
        ezseVar.getClass();
        eqdo eqdoVarA = eqft.a(ezseVar);
        if (!eqefVar.a(eqdoVarA)) {
            throw new eqfm(i, "Received incompatible group type and group features.");
        }
        ejvj ejvjVarFH2 = new eqgp(eqefVar).fH();
        try {
            evtg evtgVar = ezrpVar.e;
            evtgVar.getClass();
            ArrayList arrayList = new ArrayList(fcva.p(evtgVar, 10));
            Iterator<E> it = evtgVar.iterator();
            while (it.hasNext()) {
                Object objFM2 = ejvjVarFH2.fM((ezrs) it.next());
                objFM2.getClass();
                arrayList.add((eqea) objFM2);
            }
            fcti fctiVar = new fcti(new eqds(eqdcVar.a(), eqedVar, eqdoVarA, ekfv.f(arrayList)), e(ezolVar, i));
            Object objG = this.b.g((eqds) fctiVar.a, (ezol) fctiVar.b, instant, eqfuVar, fcxyVar);
            return objG == fcyl.a ? objG : fctx.a;
        } catch (IllegalStateException e) {
            throw new eqfm(i, "Received notification with incompatible group type and member role.", e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final ezol e(ezol ezolVar, int i) {
        felm felmVarB = felm.b(ezolVar.b);
        if (felmVarB == null) {
            felmVarB = felm.UNRECOGNIZED;
        }
        felmVarB.getClass();
        if (a.contains(felmVarB)) {
            return ezolVar;
        }
        eqej eqejVarC = new eqeg().c();
        ((eqeg) eqejVarC).a = "Handling unsupported requester ID type, " + felmVarB.a() + " as an empty group updater for GroupMessage of type " + ezjc.b(i);
        cmyu.a(eqejVarC.a());
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eqfk
    public final Iterable a() {
        return fcva.b(ezji.GROUP);
    }

    /* JADX DEBUG: Class process forced to load method for inline: exza.a(exze):exzg */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.eqfk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ezjj ezjjVar, fcxy fcxyVar) throws Throwable {
        eqfe eqfeVar;
        fhaz fhazVar;
        eqcx e;
        fhaz fhazVar2;
        ezjj ezjjVar2;
        exzf exzfVar;
        if (fcxyVar instanceof eqfe) {
            eqfeVar = (eqfe) fcxyVar;
            int i = eqfeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                eqfeVar.c = i - Integer.MIN_VALUE;
            } else {
                eqfeVar = new eqfe(this, fcxyVar);
            }
        }
        Object objC = eqfeVar.a;
        Object obj = fcyl.a;
        int i2 = eqfeVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            boolean z = this.d;
            if (z) {
                fhazVar = ezjjVar.n;
                if (fhazVar == null) {
                    fhazVar = fhaz.a;
                }
            } else {
                fhazVar = null;
            }
            if (z) {
                try {
                    eqei eqeiVar = this.c;
                    exzf exzfVarD = eqfc.d(ezjjVar);
                    exzn exznVar = (exzn) exzo.a.createBuilder();
                    exznVar.getClass();
                    exze exzeVar = (exze) exzg.a.createBuilder();
                    exzeVar.getClass();
                    exza.b(exzfVarD, exzeVar);
                    exza.d(4, exzeVar);
                    exza.e(5, exzeVar);
                    exzc.b(exza.a(exzeVar), exznVar);
                    if (fhazVar != null) {
                        String str = fhazVar.b;
                        str.getClass();
                        exzc.e(str, exznVar);
                    }
                    eqeiVar.a(exzc.a(exznVar));
                } catch (eqcx e2) {
                    e = e2;
                    fhazVar2 = fhazVar;
                    eqei eqeiVar2 = this.c;
                    if (e instanceof eqfm) {
                    }
                    eqeiVar2.a(eqfc.a(e, exzfVar, fhazVar2));
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    this.c.a(eqfc.a(th, eqfc.d(ezjjVar), fhazVar));
                    throw th;
                }
            }
            eqfeVar.d = ezjjVar;
            eqfeVar.e = fhazVar;
            eqfeVar.c = 1;
            objC = c(ezjjVar, eqfeVar);
            if (objC == obj) {
                return obj;
            }
            ezjjVar2 = ezjjVar;
            fhazVar2 = fhazVar;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fhazVar2 = eqfeVar.e;
            ezjjVar2 = eqfeVar.d;
            try {
                fctl.b(objC);
            } catch (eqcx e3) {
                e = e3;
                eqei eqeiVar22 = this.c;
                if (e instanceof eqfm) {
                    exzfVar = exzf.GROUP_OPERATION_UNSPECIFIED;
                } else {
                    int i3 = ((eqfm) e).c;
                    if (i3 == 0) {
                        throw null;
                    }
                    int i4 = i3 - 2;
                    if (i4 == -1 || i4 == 0) {
                        exzfVar = exzf.GROUP_OPERATION_UNSPECIFIED;
                    } else {
                        switch (i4) {
                            case 5:
                                exzfVar = exzf.CREATE_GROUP;
                                break;
                            case 6:
                                exzfVar = exzf.ADD_GROUP_USERS;
                                break;
                            case 7:
                                exzfVar = exzf.KICK_GROUP_USERS;
                                break;
                            case 8:
                                exzfVar = exzf.GROUP_PROFILE_UPDATED;
                                break;
                            case 9:
                                break;
                            case 10:
                                exzfVar = exzf.CHANGE_GROUP_INFO;
                                break;
                            default:
                                throw new fctg();
                        }
                    }
                }
                eqeiVar22.a(eqfc.a(e, exzfVar, fhazVar2));
                throw e;
            } catch (Throwable th2) {
                th = th2;
                fhazVar = fhazVar2;
                ezjjVar = ezjjVar2;
                this.c.a(eqfc.a(th, eqfc.d(ezjjVar), fhazVar));
                throw th;
            }
        }
        eqei eqeiVar3 = this.c;
        exzn exznVar2 = (exzn) exzo.a.createBuilder();
        exznVar2.getClass();
        exze exzeVar2 = (exze) exzg.a.createBuilder();
        exzeVar2.getClass();
        exza.b((exzf) objC, exzeVar2);
        exza.d(4, exzeVar2);
        exza.e(3, exzeVar2);
        exzc.b(exza.a(exzeVar2), exznVar2);
        if (fhazVar2 != null) {
            String str2 = fhazVar2.b;
            str2.getClass();
            exzc.e(str2, exznVar2);
        }
        eqeiVar3.a(exzc.a(exznVar2));
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x01da, code lost:
    
        if (r1 != r11) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x024d, code lost:
    
        if (r1 != r11) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0328, code lost:
    
        if (r1 != r11) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x0376, code lost:
    
        if (r1 != r11) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x037b, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0132, code lost:
    
        if (r1 == r11) goto L231;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ezjj ezjjVar, fcxy fcxyVar) throws Throwable {
        eqff eqffVar;
        Object objE;
        Object objF;
        evvh evvhVar;
        Object objD;
        String str;
        String str2;
        if (fcxyVar instanceof eqff) {
            eqffVar = (eqff) fcxyVar;
            int i = eqffVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                eqffVar.c = i - Integer.MIN_VALUE;
            } else {
                eqffVar = new eqff(this, fcxyVar);
            }
        }
        eqff eqffVar2 = eqffVar;
        Object obj = eqffVar2.a;
        Object obj2 = fcyl.a;
        int i2 = eqffVar2.c;
        if (i2 != 0) {
            if (i2 == 1) {
                fctl.b(obj);
                return exzf.CREATE_GROUP;
            }
            if (i2 == 2) {
                fctl.b(obj);
                return exzf.ADD_GROUP_USERS;
            }
            if (i2 == 3) {
                fctl.b(obj);
                return exzf.KICK_GROUP_USERS;
            }
            if (i2 == 4) {
                fctl.b(obj);
                return exzf.GROUP_PROFILE_UPDATED;
            }
            if (i2 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return exzf.CHANGE_GROUP_INFO;
        }
        fctl.b(obj);
        ezjd ezjdVarB = eqfc.b(ezjjVar);
        int iC = ezjc.c(ezjdVarB.e);
        if (iC == 0) {
            iC = 1;
        }
        int i3 = iC - 2;
        if (i3 == -1 || i3 == 0) {
            throw new eqfm(iC, "Invalid GroupMessage.");
        }
        switch (i3) {
            case 5:
                if (ezjdVarB.c != 105) {
                    throw eqfc.c(iC, "CreateGroup");
                }
                break;
            case 6:
                if (ezjdVarB.c != 106) {
                    throw eqfc.c(iC, "AddGroupUsers");
                }
                break;
            case 7:
                if (ezjdVarB.c != 107) {
                    throw eqfc.c(iC, "KickGroupUsers");
                }
                break;
            case 8:
                if (ezjdVarB.c != 108) {
                    throw eqfc.c(iC, "ChangeGroupProfile");
                }
                break;
            case 9:
                if (ezjdVarB.c != 109) {
                    throw eqfc.c(iC, "ChangeGroupMemberRole");
                }
                break;
            case 10:
                if (ezjdVarB.c != 110) {
                    throw eqfc.c(iC, "ChangeGroupInfo");
                }
                break;
            default:
                throw new fctg();
        }
        ezol ezolVar = ezjjVar.i;
        if (ezolVar == null) {
            ezolVar = ezol.a;
        }
        ezolVar.getClass();
        int iC2 = ezjc.c(ezjdVarB.e);
        if (iC2 == 0) {
            iC2 = 1;
        }
        int i4 = iC2 - 2;
        if (i4 != -1 && i4 != 0) {
            switch (i4) {
                case 5:
                    ezqx ezqxVar = ezjdVarB.c == 105 ? (ezqx) ezjdVarB.d : ezqx.a;
                    ezqxVar.getClass();
                    eqfu eqfuVarA = this.e.a(ezjjVar);
                    eqffVar2.c = 1;
                    ezrp ezrpVar = ezqxVar.d;
                    if (ezrpVar == null) {
                        ezrpVar = ezrp.a;
                    }
                    ezrpVar.getClass();
                    ezol ezolVar2 = ezqxVar.b;
                    if (ezolVar2 == null) {
                        ezolVar2 = ezol.a;
                    }
                    ezolVar2.getClass();
                    Instant instantB = eonw.b(ezqxVar.c);
                    instantB.getClass();
                    Object objD2 = d(ezrpVar, ezolVar2, instantB, 7, eqfuVarA, eqffVar2);
                    if (objD2 != obj2) {
                        objD2 = fctx.a;
                        break;
                    }
                    break;
                case 6:
                    ezqh ezqhVar = ezjdVarB.c == 106 ? (ezqh) ezjdVarB.d : ezqh.a;
                    ezqhVar.getClass();
                    eqfu eqfuVarA2 = this.e.a(ezjjVar);
                    eqffVar2.c = 2;
                    if (ezqhVar.e.size() == 0) {
                        throw new eqfm(8, "Received empty notification of adding users to a group.");
                    }
                    Instant instantB2 = eonw.b(ezqhVar.c);
                    instantB2.getClass();
                    if (!ezqhVar.e.contains(ezolVar)) {
                        eqfa eqfaVar = this.b;
                        ezrp ezrpVar2 = ezqhVar.d;
                        if (ezrpVar2 == null) {
                            ezrpVar2 = ezrp.a;
                        }
                        ezol ezolVar3 = ezrpVar2.c;
                        if (ezolVar3 == null) {
                            ezolVar3 = ezol.a;
                        }
                        ezolVar3.getClass();
                        evtg evtgVar = ezqhVar.e;
                        evtgVar.getClass();
                        ezol ezolVar4 = ezqhVar.b;
                        if (ezolVar4 == null) {
                            ezolVar4 = ezol.a;
                        }
                        ezolVar4.getClass();
                        objE = eqfaVar.e(ezolVar3, evtgVar, e(ezolVar4, 8), instantB2, eqfuVarA2, eqffVar2);
                        if (objE != obj2) {
                            objE = fctx.a;
                            break;
                        }
                    } else {
                        ezrp ezrpVar3 = ezqhVar.d;
                        if (ezrpVar3 == null) {
                            ezrpVar3 = ezrp.a;
                        }
                        evtg evtgVar2 = ezrpVar3.e;
                        evtgVar2.getClass();
                        ArrayList arrayList = new ArrayList(fcva.p(evtgVar2, 10));
                        Iterator<E> it = evtgVar2.iterator();
                        while (it.hasNext()) {
                            ezol ezolVar5 = ((ezrs) it.next()).c;
                            if (ezolVar5 == null) {
                                ezolVar5 = ezol.a;
                            }
                            arrayList.add(ezolVar5);
                        }
                        evtg evtgVar3 = ezqhVar.e;
                        evtgVar3.getClass();
                        if (!arrayList.containsAll(evtgVar3)) {
                            eqej eqejVarD = new eqeg().d();
                            ((eqeg) eqejVarD).a = "AddGroupUsersPush GroupInfo does not contain all added users.";
                            cmyu.a(eqejVarD.a());
                        }
                        ezrp ezrpVar4 = ezqhVar.d;
                        if (ezrpVar4 == null) {
                            ezrpVar4 = ezrp.a;
                        }
                        ezrpVar4.getClass();
                        ezol ezolVar6 = ezqhVar.b;
                        if (ezolVar6 == null) {
                            ezolVar6 = ezol.a;
                        }
                        ezolVar6.getClass();
                        objE = d(ezrpVar4, ezolVar6, instantB2, 8, eqfuVarA2, eqffVar2);
                        if (objE != obj2) {
                            objE = fctx.a;
                            break;
                        }
                    }
                    break;
                case 7:
                    ezru ezruVar = ezjdVarB.c == 107 ? (ezru) ezjdVarB.d : ezru.a;
                    ezruVar.getClass();
                    eqfu eqfuVarA3 = this.e.a(ezjjVar);
                    eqffVar2.c = 3;
                    if (ezruVar.e.size() == 0) {
                        throw new eqfm(9, "Received empty notification of removing users from a group.");
                    }
                    ezrp ezrpVar5 = ezruVar.d;
                    if (ezrpVar5 == null) {
                        ezrpVar5 = ezrp.a;
                    }
                    ezol ezolVar7 = ezrpVar5.c;
                    if (ezolVar7 == null) {
                        ezolVar7 = ezol.a;
                    }
                    ezol ezolVar8 = ezolVar7;
                    ezolVar8.getClass();
                    Instant instantB3 = eonw.b(ezruVar.c);
                    instantB3.getClass();
                    ezol ezolVar9 = ezruVar.b;
                    if (ezolVar9 == null) {
                        ezolVar9 = ezol.a;
                    }
                    ezolVar9.getClass();
                    ezol ezolVarE = e(ezolVar9, 9);
                    if (!ezruVar.e.contains(ezolVar)) {
                        eqfa eqfaVar2 = this.b;
                        evtg evtgVar4 = ezruVar.e;
                        evtgVar4.getClass();
                        objF = eqfaVar2.f(ezolVar8, evtgVar4, ezolVarE, instantB3, eqfuVarA3, eqffVar2);
                        if (objF != obj2) {
                            objF = fctx.a;
                            break;
                        }
                    } else {
                        objF = this.b.h(ezolVar8, ezolVarE, instantB3, eqfuVarA3, eqffVar2);
                        if (objF != obj2) {
                            objF = fctx.a;
                            break;
                        }
                    }
                    break;
                case 8:
                    ezqr ezqrVar = ezjdVarB.c == 108 ? (ezqr) ezjdVarB.d : ezqr.a;
                    ezqrVar.getClass();
                    eqfu eqfuVarA4 = this.e.a(ezjjVar);
                    eqffVar2.c = 4;
                    ezrp ezrpVar6 = ezqrVar.e;
                    if (ezrpVar6 == null) {
                        ezrpVar6 = ezrp.a;
                    }
                    ezol ezolVar10 = ezrpVar6.c;
                    if (ezolVar10 == null) {
                        ezolVar10 = ezol.a;
                    }
                    ezol ezolVar11 = ezolVar10;
                    ezolVar11.getClass();
                    ezot ezotVar = ezqrVar.f;
                    if (ezotVar == null) {
                        ezotVar = ezot.a;
                    }
                    ezotVar.getClass();
                    evvh evvhVarA = eyyk.a(ezotVar);
                    eqdw eqdwVarA = null;
                    Optional optionalOfNullable = Optional.ofNullable(evvhVarA != null ? evvhVarA.b : null);
                    evvh evvhVarB = eyyk.b(ezotVar);
                    Optional optionalOfNullable2 = Optional.ofNullable((evvhVarB == null || (str2 = evvhVarB.b) == null) ? null : new eqdp(str2));
                    if ((ezotVar.b & 8) != 0) {
                        evvhVar = ezotVar.e;
                        if (evvhVar == null) {
                            evvhVar = evvh.a;
                        }
                    } else {
                        evvhVar = null;
                    }
                    if (evvhVar != null && (str = evvhVar.b) != null) {
                        eqdwVarA = eqdt.a(str);
                    }
                    eqee eqeeVar = new eqee(optionalOfNullable, optionalOfNullable2, Optional.ofNullable(eqdwVarA), null, 8);
                    if (!eqeeVar.a()) {
                        Instant instantB4 = eonw.b(ezqrVar.d);
                        instantB4.getClass();
                        eqfa eqfaVar3 = this.b;
                        ezol ezolVar12 = ezqrVar.c;
                        if (ezolVar12 == null) {
                            ezolVar12 = ezol.a;
                        }
                        ezolVar12.getClass();
                        objD = eqfaVar3.d(ezolVar11, eqeeVar, e(ezolVar12, 10), instantB4, eqfuVarA4, eqffVar2);
                        if (objD != obj2) {
                            objD = fctx.a;
                            break;
                        }
                    } else {
                        objD = fctx.a;
                        break;
                    }
                    break;
                case 9:
                    break;
                case 10:
                    ezqn ezqnVar = ezjdVarB.c == 110 ? (ezqn) ezjdVarB.d : ezqn.a;
                    ezqnVar.getClass();
                    this.e.a(ezjjVar);
                    eqffVar2.c = 5;
                    ezrp ezrpVar7 = ezqnVar.b;
                    if (ezrpVar7 == null) {
                        ezrpVar7 = ezrp.a;
                    }
                    ezol ezolVar13 = ezrpVar7.c;
                    if (ezolVar13 == null) {
                        ezolVar13 = ezol.a;
                    }
                    ezolVar13.getClass();
                    ezrp ezrpVar8 = ezqnVar.b;
                    if (ezrpVar8 == null) {
                        ezrpVar8 = ezrp.a;
                    }
                    ezse ezseVar = ezrpVar8.h;
                    if (ezseVar == null) {
                        ezseVar = ezse.a;
                    }
                    ezseVar.getClass();
                    eqdo eqdoVarA = eqft.a(ezseVar);
                    eonw.b(ezqnVar.c).getClass();
                    Object objJ = this.b.j(ezolVar13, eqdoVarA, eqffVar2);
                    if (objJ != obj2) {
                        objJ = fctx.a;
                        break;
                    }
                    break;
                default:
                    throw new fctg();
            }
        }
        throw new eqfm(iC2, "Unsupported operation on groups: ".concat(ezjc.a(iC2)));
    }
}
