package defpackage;

import androidx.car.app.model.Alert;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dseu implements ejug {
    private final dseh a;
    private final dsah b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dseu(dseh dsehVar, dsah dsahVar) {
        this.a = dsehVar;
        this.b = dsahVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v0, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r8v0, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c8  */
    @Override // defpackage.ejug
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ boolean b(Object obj, Object obj2) {
        evtg evtgVar;
        dseb dsebVar;
        int i;
        int i2;
        int i3;
        dseh dsehVar;
        Iterator it;
        etks etksVar = (etks) obj;
        dseb dsebVar2 = (dseb) obj2;
        int i4 = 1;
        int i5 = 0;
        if (etksVar == null) {
            this.b.k(dsebVar2.a(), true, new ekph(evon.TARGETING_FAILED_REASON_NULL_INPUT_TERM_OR_CONTEXT));
            return false;
        }
        evtg evtgVar2 = etksVar.b;
        if (evtgVar2.isEmpty()) {
            this.b.k(dsebVar2.a(), false, ekon.a);
            return true;
        }
        HashSet hashSet = new HashSet();
        int i6 = 0;
        while (i6 < evtgVar2.size()) {
            dseh dsehVar2 = this.a;
            etko etkoVar = (etko) evtgVar2.get(i6);
            if (etkoVar != null) {
                for (etkr etkrVar : etkoVar.b) {
                    int i7 = etkrVar.c;
                    int iA = etkq.a(i7);
                    if (iA == 0) {
                        throw null;
                    }
                    int i8 = iA - 1;
                    if (i8 == 0) {
                        evtgVar = evtgVar2;
                        dsebVar = dsebVar2;
                        dseh dsehVar3 = ((dset) dsehVar2).a;
                        if (etkrVar != null) {
                            etlc etlcVar = i7 == 2 ? (etlc) etkrVar.d : etlc.a;
                            int i9 = etlcVar.d;
                            int i10 = etlcVar.e;
                            int i11 = i10 == 0 ? Alert.DURATION_SHOW_INDEFINITELY : i10;
                            Iterator it2 = etlcVar.c.iterator();
                            int iIntValue = 0;
                            while (it2.hasNext()) {
                                etkv etkvVar = (etkv) it2.next();
                                int i12 = etkvVar.b;
                                int iA2 = etku.a(i12);
                                int i13 = iA2 - 1;
                                if (iA2 == 0) {
                                    throw null;
                                }
                                if (i13 == 0) {
                                    dsehVar = dsehVar3;
                                    it = it2;
                                    etkl etklVarA = dsen.a(i12 == 1 ? (etkl) etkvVar.c : etkl.a);
                                    if (dsebVar.c().containsKey(etklVarA)) {
                                        iIntValue += ((Integer) dsebVar.c().get(etklVarA)).intValue();
                                    }
                                } else if (i13 != 1) {
                                    dsehVar = dsehVar3;
                                    it = it2;
                                } else {
                                    ekqg ekqgVarListIterator = dsebVar.e().entrySet().listIterator();
                                    while (ekqgVarListIterator.hasNext()) {
                                        Map.Entry entry = (Map.Entry) ekqgVarListIterator.next();
                                        etot etotVar = (etot) entry.getKey();
                                        dseh dsehVar4 = dsehVar3;
                                        Iterator it3 = it2;
                                        etot etotVar2 = etkvVar.b == 2 ? (etot) etkvVar.c : etot.a;
                                        etor etorVarB = etor.b(etotVar.d);
                                        if (etorVarB == null) {
                                            etorVarB = etor.UNKNOWN;
                                        }
                                        int i14 = iIntValue;
                                        etor etorVarB2 = etor.b(etotVar2.d);
                                        if (etorVarB2 == null) {
                                            etorVarB2 = etor.UNKNOWN;
                                        }
                                        if (etorVarB == etorVarB2 && (etotVar2.c.size() == 0 || dsen.b(etotVar.c, etotVar2))) {
                                            iIntValue = i14 + ((Integer) entry.getValue()).intValue();
                                            it2 = it3;
                                            dsehVar3 = dsehVar4;
                                        } else {
                                            it2 = it3;
                                            dsehVar3 = dsehVar4;
                                            iIntValue = i14;
                                        }
                                    }
                                }
                                it2 = it;
                                dsehVar3 = dsehVar;
                            }
                            dseh dsehVar5 = dsehVar3;
                            if ((i9 <= iIntValue && iIntValue < i11) == etkrVar.e) {
                                ((dsem) dsehVar5).a.c(dsebVar.a(), "%s", String.format(Locale.US, "Invalid count. \ncount: %d \nmin inclusive: %d\nmax exclusive: %d \nshould negate: %s", Integer.valueOf(iIntValue), Integer.valueOf(i9), Integer.valueOf(i11), Boolean.valueOf(etkrVar.e)));
                                hashSet.add(evon.TARGETING_FAILED_REASON_EVENT_COUNT_NOT_IN_RANGE);
                            } else {
                                evtgVar2 = evtgVar;
                                dsebVar2 = dsebVar;
                                i4 = 1;
                                i5 = 0;
                            }
                        } else {
                            hashSet.add(evon.TARGETING_FAILED_REASON_NULL_INPUT_TERM_OR_CONTEXT);
                        }
                        i = 1;
                    } else if (i8 != i4) {
                        if (i8 != 3) {
                            hashSet.add(evon.TARGETING_FAILED_REASON_UNKNOWN_TARGETING_CLAUSE_TYPE);
                        } else {
                            dseh dsehVar6 = ((dset) dsehVar2).c;
                            if (etkrVar != null) {
                                etgd etgdVarB = etgd.b((i7 == 5 ? (etkd) etkrVar.d : etkd.a).c);
                                if (etgdVarB == null) {
                                    etgdVarB = etgd.ANDROID_PERMISSION_TYPE_UNSPECIFIED;
                                }
                                etgdVarB.getClass();
                                if (etgdVarB == etgd.ANDROID_POST_NOTIFICATIONS) {
                                    dses dsesVar = (dses) dsehVar6;
                                    if (dxuh.e(dsesVar.c)) {
                                        String strA = dsbf.a(etgdVarB);
                                        dses dsesVar2 = (dses) dsehVar6;
                                        if (dxuh.a(dsesVar2.c, strA)) {
                                            dsesVar2.b.c(dsebVar2.a(), "Filtered as user already has permission.", new Object[i5]);
                                            dses.a.o().q("Filtered as user already has permission.");
                                            hashSet.add(evon.TARGETING_FAILED_REASON_PERMISSION_ALREADY_GRANTED);
                                        } else if ((etkrVar.c == 5 ? (etkd) etkrVar.d : etkd.a).d <= 0) {
                                            continue;
                                        } else {
                                            Integer num = (Integer) dsebVar2.d().get(strA);
                                            if ((num != null ? num.intValue() : i5) < (etkrVar.c == 5 ? (etkd) etkrVar.d : etkd.a).d) {
                                                dsesVar2.b.c(dsebVar2.a(), "Filtered as the request count lower bound was not reached.", new Object[i5]);
                                                dses.a.o().q("Filtered as the request count lower bound was not reached.");
                                                hashSet.add(evon.TARGETING_FAILED_REASON_REQUEST_COUNT_BOUND_NOT_MET);
                                            }
                                        }
                                    } else {
                                        dsesVar.b.c(dsebVar2.a(), "Filtered as notifications permission is only needed on Android T+", new Object[i5]);
                                        dses.a.o().q("Filtered as notifications permission is only needed on Android T+");
                                        hashSet.add(evon.TARGETING_FAILED_REASON_INCOMPATIBLE_ANDROID_OR_APP_SDK);
                                    }
                                }
                            } else {
                                hashSet.add(evon.TARGETING_FAILED_REASON_NULL_INPUT_TERM_OR_CONTEXT);
                            }
                        }
                        evtgVar = evtgVar2;
                        dsebVar = dsebVar2;
                        i = i4;
                    } else {
                        dseh dsehVar7 = ((dset) dsehVar2).b;
                        if (etkrVar != null) {
                            etkj etkjVar = i7 == 3 ? (etkj) etkrVar.d : etkj.a;
                            if (dsebVar2.b().containsKey(etkjVar.e)) {
                                dsss dsssVar = (dsss) dsebVar2.b().get(etkjVar.e);
                                if (dsssVar.b() - 1 != i4) {
                                    ((dsef) dsehVar7).b.c(dsebVar2.a(), "Unknown app state kind", new Object[i5]);
                                    hashSet.add(evon.TARGETING_FAILED_REASON_UNKNOWN_APP_STATE_KIND);
                                } else if (etkjVar.c == 2) {
                                    etmk etmkVar = (etmk) etkjVar.d;
                                    int i15 = etmkVar.c;
                                    int i16 = etmkVar.d;
                                    if (i16 == 0) {
                                        i16 = Alert.DURATION_SHOW_INDEFINITELY;
                                    }
                                    int iA3 = dsssVar.a();
                                    if (i15 > iA3 || iA3 >= i16) {
                                        i2 = i4;
                                        i3 = i5;
                                    } else {
                                        i2 = i4;
                                        i3 = i5;
                                        i5 = i2;
                                    }
                                    int i17 = i5 != etkrVar.e ? i2 : i3;
                                    if (i17 == 0) {
                                        Locale locale = Locale.US;
                                        evtgVar = evtgVar2;
                                        String str = etkjVar.e;
                                        Integer numValueOf = Integer.valueOf(iA3);
                                        Integer numValueOf2 = Integer.valueOf(i15);
                                        Integer numValueOf3 = Integer.valueOf(i16);
                                        Boolean boolValueOf = Boolean.valueOf(etkrVar.e);
                                        Object[] objArr = new Object[5];
                                        objArr[i3] = str;
                                        objArr[i2] = numValueOf;
                                        objArr[2] = numValueOf2;
                                        objArr[3] = numValueOf3;
                                        objArr[4] = boolValueOf;
                                        dsebVar = dsebVar2;
                                        String str2 = String.format(locale, "Invalid app state %s (integer). \nvalue: %d \nmin inclusive: %d\nmax exclusive: %d \nshould negate: %s", objArr);
                                        dsbr dsbrVar = ((dsef) dsehVar7).b;
                                        dsbi dsbiVarA = dsebVar.a();
                                        Object[] objArr2 = new Object[i2];
                                        objArr2[i3] = str2;
                                        dsbrVar.c(dsbiVarA, "%s", objArr2);
                                        hashSet.add(evon.TARGETING_FAILED_REASON_APP_STATE_COUNT_NOT_IN_RANGE);
                                    } else {
                                        evtgVar = evtgVar2;
                                        dsebVar = dsebVar2;
                                    }
                                    ((eksl) dsef.a.o().h("com/google/android/libraries/internal/growth/growthkit/internal/predicates/impl/AppStateTargetingTermPredicate", "apply", 90, "AppStateTargetingTermPredicate.java")).K("Passed app state validation %s (integer). \nvalue: %d \nmin inclusive: %d\nmax exclusive: %d \nshould negate: %s", etkjVar.e, Integer.valueOf(iA3), Integer.valueOf(i15), Integer.valueOf(i16), Boolean.valueOf(etkrVar.e));
                                    if (i17 != 0) {
                                        i5 = i3;
                                        evtgVar2 = evtgVar;
                                        dsebVar2 = dsebVar;
                                        i4 = 1;
                                    }
                                } else {
                                    evtgVar = evtgVar2;
                                    dsebVar = dsebVar2;
                                    ((dsef) dsehVar7).b.c(dsebVar.a(), "Integer app state does not have satisfied_range", new Object[i5]);
                                    hashSet.add(evon.TARGETING_FAILED_REASON_MISSING_APP_STATE_SATISFIED_RANGE);
                                }
                            } else {
                                dsbr dsbrVar2 = ((dsef) dsehVar7).b;
                                dsbi dsbiVarA2 = dsebVar2.a();
                                String str3 = etkjVar.e;
                                Object[] objArr3 = new Object[i4];
                                objArr3[i5] = str3;
                                dsbrVar2.c(dsbiVarA2, "Missing required app state [%s]", objArr3);
                                hashSet.add(evon.TARGETING_FAILED_REASON_MISSING_APP_STATE);
                            }
                            evtgVar = evtgVar2;
                            dsebVar = dsebVar2;
                            i = i4;
                        } else {
                            evtgVar = evtgVar2;
                            dsebVar = dsebVar2;
                            hashSet.add(evon.TARGETING_FAILED_REASON_NULL_INPUT_TERM_OR_CONTEXT);
                        }
                        i = 1;
                    }
                }
                this.b.k(dsebVar2.a(), false, ekon.a);
                return true;
            }
            evtgVar = evtgVar2;
            dsebVar = dsebVar2;
            i = i4;
            hashSet.add(evon.TARGETING_FAILED_REASON_NULL_INPUT_TERM_OR_CONTEXT);
            i6++;
            i4 = i;
            evtgVar2 = evtgVar;
            dsebVar2 = dsebVar;
            i5 = 0;
        }
        this.b.k(dsebVar2.a(), i4, ekhx.o(hashSet));
        return false;
    }
}
