package defpackage;

import android.text.SpannableStringBuilder;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wvp implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ wvu b;
    final /* synthetic */ wvi c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wvp(fdpm fdpmVar, wvu wvuVar, wvi wviVar) {
        this.a = fdpmVar;
        this.b = wvuVar;
        this.c = wviVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        wvo wvoVar;
        Object djdyVar;
        if (fcxyVar instanceof wvo) {
            wvoVar = (wvo) fcxyVar;
            int i = wvoVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                wvoVar.b = i - Integer.MIN_VALUE;
            } else {
                wvoVar = new wvo(this, fcxyVar);
            }
        }
        Object obj2 = wvoVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wvoVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Map map = (Map) obj;
            final wvu wvuVar = this.b;
            final wvi wviVar = this.c;
            ArrayList arrayList = new ArrayList();
            Iterator it = wviVar.a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                final cilt ciltVar = (cilt) it.next();
                ResolvedRecipient resolvedRecipient = (ResolvedRecipient) map.get(ciltVar.c);
                if (resolvedRecipient == null) {
                    ekrw ekrwVarJ = wvu.a.j();
                    ekrwVarJ.X(eksq.a, "BugleMentions");
                    ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/mentions/MentionSuggestionsUiAdapterImpl", "createMentionSuggestionsUiData", 84, "MentionSuggestionsUiAdapterImpl.kt")).q("Ignoring mention due to race condition in membership state");
                    wvuVar.f.c("Bugle.RcsGroups.Mentions.InvalidMembershipState.Count");
                } else {
                    djdyVar = new djhz(new dkrk(wvuVar.d.c(resolvedRecipient), null, 0, 0, 0.0f, null, 62), ciltVar.a.concat(ciltVar.b), new fdae() { // from class: wvm
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        /* JADX DEBUG: Multi-variable search result rejected for r4v19, resolved type: E */
                        /* JADX DEBUG: Multi-variable search result rejected for r4v22, resolved type: E */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:31:0x0109  */
                        /* JADX WARN: Removed duplicated region for block: B:60:0x0190  */
                        @Override // defpackage.fdae
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object invoke() {
                            wvu wvuVar2;
                            int i3;
                            dnih dnihVar;
                            cilt ciltVar2;
                            Object cilsVar;
                            cilo ciloVarB;
                            int iA;
                            int size;
                            wvu wvuVar3 = wvuVar;
                            fdvc fdvcVar = wvuVar3.h;
                            if (fdvcVar == null) {
                                fdbq.c("mentionSuggestionsTrackerState");
                                fdvcVar = null;
                            }
                            wvi wviVar2 = wviVar;
                            wvi wviVar3 = (wvi) fdvcVar.c();
                            if (fdbq.f(wviVar3, wviVar2)) {
                                dnjo dnjoVar = wviVar3.b;
                                dnih dnihVar2 = wvuVar3.c;
                                if (fdbq.f(dnjoVar, dnihVar2.a())) {
                                    cilt ciltVar3 = ciltVar;
                                    int i4 = dnjoVar.a;
                                    cilq cilqVar = wviVar3.c;
                                    if (cilqVar != null) {
                                        ciltVar3.getClass();
                                        cilo ciloVar = new cilo(i4 - ciltVar3.a.length(), ciltVar3.b.length() + i4, ciltVar3.c);
                                        int i5 = ciloVar.b;
                                        eknz eknzVarA = ciln.a(i5, i4);
                                        if (!eknzVarA.k() || cilqVar.c(i4)) {
                                            ekhu ekhuVar = cilqVar.b;
                                            ekgb ekhrVar = ekhuVar.c;
                                            ekhp ekhpVar = new ekhp();
                                            ekdx ekdxVar = eknzVarA.b;
                                            int iB = ekpl.b(ekhrVar, ekhpVar, ekdxVar, ekno.a, 1, 2);
                                            i3 = i4;
                                            if (iB >= ekhrVar.size() || !((eknz) ekhrVar.get(iB)).j(eknzVarA) || ((eknz) ekhrVar.get(iB)).e(eknzVarA).k()) {
                                                if (iB > 0) {
                                                    int i6 = iB - 1;
                                                    if (((eknz) ekhrVar.get(i6)).j(eknzVarA) && !((eknz) ekhrVar.get(i6)).e(eknzVarA).k()) {
                                                        if (!ekhrVar.isEmpty()) {
                                                            eknz eknzVarC = ekhuVar.c();
                                                            if (eknzVarA.i(eknzVarC)) {
                                                                wvuVar2 = wvuVar3;
                                                                dnihVar = dnihVar2;
                                                                ciltVar2 = ciltVar3;
                                                            } else if (eknzVarA.j(eknzVarC)) {
                                                                if (ekhrVar.isEmpty() || eknzVarA.k()) {
                                                                    wvuVar2 = wvuVar3;
                                                                    dnihVar = dnihVar2;
                                                                    ciltVar2 = ciltVar3;
                                                                    ekhrVar = ekoe.a;
                                                                } else if (eknzVarA.i(ekhuVar.c())) {
                                                                    wvuVar2 = wvuVar3;
                                                                    dnihVar = dnihVar2;
                                                                    ciltVar2 = ciltVar3;
                                                                } else {
                                                                    ciltVar2 = ciltVar3;
                                                                    if (ekdxVar != ekdv.a) {
                                                                        dnihVar = dnihVar2;
                                                                        iA = ekpl.a(ekhrVar, new ejvr() { // from class: ekhq
                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                            @Override // defpackage.ejvr
                                                                            public final Object apply(Object obj3) {
                                                                                return ((eknz) obj3).c;
                                                                            }
                                                                        }, ekdxVar, 4, 2);
                                                                    } else {
                                                                        dnihVar = dnihVar2;
                                                                        iA = 0;
                                                                    }
                                                                    ekdx ekdxVar2 = eknzVarA.c;
                                                                    if (ekdxVar2 != ekdt.a) {
                                                                        wvuVar2 = wvuVar3;
                                                                        size = ekpl.a(ekhrVar, new ekhp(), ekdxVar2, 3, 2);
                                                                    } else {
                                                                        wvuVar2 = wvuVar3;
                                                                        size = ekhrVar.size();
                                                                    }
                                                                    int i7 = size - iA;
                                                                    ekhrVar = i7 == 0 ? ekoe.a : new ekhr(ekhuVar, i7, iA, eknzVarA);
                                                                }
                                                                ekhuVar = new ekhu(ekhrVar);
                                                            } else {
                                                                wvuVar2 = wvuVar3;
                                                                dnihVar = dnihVar2;
                                                                ciltVar2 = ciltVar3;
                                                                ekhuVar = ekhu.a;
                                                            }
                                                            ekhx ekhxVarD = ekhuVar.d();
                                                            ekhxVarD.getClass();
                                                            ciloVarB = cilqVar.b(((Integer) ((eknz) fcva.R(ekhxVarD)).g()).intValue());
                                                        }
                                                    }
                                                }
                                                wvuVar2 = wvuVar3;
                                                dnihVar = dnihVar2;
                                                ciltVar2 = ciltVar3;
                                                ciloVarB = null;
                                            }
                                        } else {
                                            ciloVarB = cilqVar.b(i4);
                                            wvuVar2 = wvuVar3;
                                            i3 = i4;
                                            dnihVar = dnihVar2;
                                            ciltVar2 = ciltVar3;
                                        }
                                        if (ciloVarB != null) {
                                            cilsVar = new cilr(ciloVarB);
                                        } else {
                                            int iA2 = cilqVar.a(i5);
                                            int i8 = ciloVar.c - i3;
                                            fcww fcwwVar = new fcww((byte[]) null);
                                            List list = cilqVar.a;
                                            fcwwVar.addAll(fcva.am(list, iA2));
                                            fcwwVar.add(ciloVar);
                                            List<cilo> listAn = fcva.an(list, list.size() - iA2);
                                            ArrayList arrayList2 = new ArrayList(fcva.p(listAn, 10));
                                            for (cilo ciloVar2 : listAn) {
                                                arrayList2.add(new cilo(ciloVar2.b + i8, ciloVar2.c + i8, ciloVar2.e));
                                            }
                                            fcwwVar.addAll(arrayList2);
                                            cilsVar = new cils(new cilq(fcva.a(fcwwVar)));
                                        }
                                    } else {
                                        wvuVar2 = wvuVar3;
                                        i3 = i4;
                                        dnihVar = dnihVar2;
                                        ciltVar2 = ciltVar3;
                                        cilsVar = null;
                                    }
                                    if (cilsVar instanceof cilr) {
                                        ekrw ekrwVarJ2 = wvu.a.j();
                                        ekrwVarJ2.X(eksq.a, "BugleMentions");
                                        ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/mentions/MentionSuggestionsUiAdapterImpl", "onClick", 119, "MentionSuggestionsUiAdapterImpl.kt")).q("Overlapping mention exists. Ignoring mention insertion and moving cursor to the end of the existing mention.");
                                        wvuVar2.f.c("Bugle.RcsGroups.Mentions.OverlappingMention.Count");
                                        int i9 = ((cilr) cilsVar).a.c;
                                        dnihVar.j(new dnjo(i9, i9));
                                    } else {
                                        dnih dnihVar3 = dnihVar;
                                        if (!(cilsVar instanceof cils) && cilsVar != null) {
                                            throw new fctg();
                                        }
                                        cilt ciltVar4 = ciltVar2;
                                        String str = ciltVar4.a;
                                        String str2 = ciltVar4.b;
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.concat(str2));
                                        anue anueVar = ciltVar4.c;
                                        wve.a(spannableStringBuilder, anueVar, 0, spannableStringBuilder.length());
                                        int i10 = i3;
                                        dnihVar3.i(new fddq(i3 - str.length(), i10), spannableStringBuilder);
                                        int length = i10 + str2.length();
                                        dnihVar3.j(new dnjo(length, length));
                                        ekrw ekrwVarE = wvu.a.e();
                                        ekrwVarE.X(eksq.a, "BugleMentions");
                                        ekrd ekrdVar = (ekrd) ekrwVarE;
                                        ekrdVar.X(cqnc.p, anueVar.a);
                                        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/mentions/MentionSuggestionsUiAdapterImpl", "onClick", 134, "MentionSuggestionsUiAdapterImpl.kt")).q("Draft mention added.");
                                    }
                                } else {
                                    ekrw ekrwVarJ3 = wvu.a.j();
                                    ekrwVarJ3.X(eksq.a, "BugleMentions");
                                    ((ekrd) ekrwVarJ3.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/mentions/MentionSuggestionsUiAdapterImpl", "onClick", 111, "MentionSuggestionsUiAdapterImpl.kt")).q("Ignoring mention insertion because the text selection changed");
                                }
                            } else {
                                ekrw ekrwVarJ4 = wvu.a.j();
                                ekrwVarJ4.X(eksq.a, "BugleMentions");
                                ((ekrd) ekrwVarJ4.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/mentions/MentionSuggestionsUiAdapterImpl", "onClick", 106, "MentionSuggestionsUiAdapterImpl.kt")).q("Ignoring mention insertion because the state changed");
                            }
                            return fctx.a;
                        }
                    });
                }
                if (djdyVar != null) {
                    arrayList.add(djdyVar);
                }
            }
            if (true == arrayList.isEmpty()) {
                arrayList = null;
            }
            djdyVar = arrayList != null ? new djdy(arrayList) : null;
            wvoVar.b = 1;
            if (fdpmVar.fO(djdyVar, wvoVar) == fcylVar) {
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
