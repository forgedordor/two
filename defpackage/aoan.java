package defpackage;

import android.net.Uri;
import android.provider.ContactsContract;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.data.common.ParticipantColor;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.DesugarCollections;
import j$.util.Map;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aoan implements anzv {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/recipient/sync/RecipientContactDataServiceImpl");
    private static final dzfh d = new dzfh("RecipientSyncDestinationMatchLatency");
    public final fcsu b;
    public final fcsu c;
    private final alrj e;
    private final fcsu f;
    private final fcsu g;
    private final fdjx h;
    private final fcsu i;
    private final fcsu j;
    private final fcsu k;
    private final fcsu l;
    private final fcsu m;
    private final fcsu n;
    private final fcsu o;
    private final fcsu p;
    private final fcsu q;
    private final fcsu r;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aoan(alrj alrjVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fdjx fdjxVar, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12, fcsu fcsuVar13, fcsu fcsuVar14) {
        alrjVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fdjxVar.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fcsuVar9.getClass();
        fcsuVar10.getClass();
        fcsuVar11.getClass();
        fcsuVar12.getClass();
        fcsuVar13.getClass();
        fcsuVar14.getClass();
        this.e = alrjVar;
        this.b = fcsuVar;
        this.f = fcsuVar2;
        this.g = fcsuVar3;
        this.h = fdjxVar;
        this.i = fcsuVar4;
        this.j = fcsuVar5;
        this.k = fcsuVar6;
        this.l = fcsuVar7;
        this.m = fcsuVar8;
        this.n = fcsuVar9;
        this.o = fcsuVar10;
        this.p = fcsuVar11;
        this.q = fcsuVar12;
        this.r = fcsuVar13;
        this.c = fcsuVar14;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final String m(avdp avdpVar) {
        String str = avdpVar.j;
        return str == null ? avdpVar.l : str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static /* synthetic */ Object n(aoan aoanVar, ekgb ekgbVar, ekgb ekgbVar2, fcxy fcxyVar, int i) {
        if (1 == (i & 1)) {
            ekgbVar = null;
        }
        if ((i & 2) != 0) {
            ekgbVar2 = null;
        }
        return aoanVar.i(ekgbVar, ekgbVar2, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final List o(Collection collection) {
        return fcva.al(collection, new aoai());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final List p(final List list, int i, final ekhx ekhxVar) {
        bsbs bsbsVarF = ParticipantsTable.f();
        bsbsVarF.ap("updateContactInfo");
        bsbsVarF.U(new Function() { // from class: aoac
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                bsbx bsbxVar = (bsbx) obj;
                bsbxVar.m(list);
                bsbxVar.j(ekhxVar);
                return bsbxVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        bsbsVarF.n(-2L);
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 1) {
                bsbsVarF.C();
                bsbsVarF.m();
                bsbsVarF.S(0);
                bsbsVarF.q(-1L);
                bsbsVarF.w();
                bsbsVarF.u();
                chpq chpqVar = chpq.PROFILE_UNSPECIFIED_SOURCE;
                bsbsVarF.F(chpqVar);
                bsbsVarF.J(chpqVar);
                bsbsVarF.p();
                bsbsVarF.a.putNull("profile_photo_uri");
                bsbsVarF.o();
                bsbsVarF.y();
            } else {
                bsbsVarF.C();
                bsbsVarF.m();
                bsbsVarF.S(0);
                bsbsVarF.q(-1L);
                bsbsVarF.w();
                bsbsVarF.u();
                bsbsVarF.F(chpq.PROFILE_UNSPECIFIED_SOURCE);
                bsbsVarF.p();
                bsbsVarF.o();
                bsbsVarF.y();
            }
        }
        bsbsVarF.am();
        ekgb ekgbVarB = bsbsVarF.b().b();
        ekgbVarB.getClass();
        return ekgbVarB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void q(brvp brvpVar, avdp avdpVar, aoad aoadVar) {
        String string;
        long j = brvpVar.q;
        if (j < 0) {
            aoadVar.a++;
        } else if (j == avdpVar.b) {
            aoadVar.b++;
        } else {
            aoadVar.c++;
        }
        fcsu fcsuVar = this.f;
        chsl chslVar = (chsl) fcsuVar.b();
        if (((aqis) this.r.b()).a()) {
            Uri uri = avdpVar.p;
            string = uri != null ? uri.toString() : null;
        } else {
            Uri uri2 = avdpVar.p;
            if (uri2 != null) {
                Integer num = avdpVar.q;
                if (num != null) {
                    Uri uriBuild = uri2.buildUpon().appendQueryParameter("photoIdTag", String.valueOf(num.intValue())).build();
                    if (uriBuild != null) {
                        uri2 = uriBuild;
                    }
                }
            } else {
                uri2 = null;
            }
            if (uri2 != null) {
                string = uri2.toString();
            }
        }
        chslVar.a(brvpVar, string);
        chsl.b(brvpVar, avdpVar.d, avdpVar.h);
        long j2 = avdpVar.b;
        brvpVar.l(j2);
        brvpVar.k(m(avdpVar));
        brvpVar.D(avdpVar.c);
        if (((aqit) this.c.b()).a()) {
            brvpVar.p(-1L);
        }
        Uri uri3 = avdpVar.p;
        if (TextUtils.isEmpty(uri3 != null ? uri3.toString() : null)) {
            ((bbax) this.b.b()).c(brvpVar);
        } else {
            bbax.d(brvpVar, new ParticipantColor(0, bbax.a(brvpVar.a()).b, 0));
        }
        brvpVar.i(brvpVar.t);
        brvpVar.h(brvpVar.s);
        brvpVar.s(brvpVar.u);
        antz antzVar = (antz) anuc.a.createBuilder();
        antzVar.getClass();
        for (avgf avgfVar : avdpVar.u) {
            DesugarCollections.unmodifiableList(((anuc) antzVar.instance).b).getClass();
            anua anuaVar = (anua) anub.a.createBuilder();
            anuaVar.getClass();
            long j3 = avgfVar.a;
            anuaVar.copyOnWrite();
            anub anubVar = (anub) anuaVar.instance;
            anubVar.b |= 1;
            anubVar.c = j3;
            String str = avgfVar.b;
            anuaVar.copyOnWrite();
            anub anubVar2 = (anub) anuaVar.instance;
            anubVar2.b |= 2;
            anubVar2.d = str;
            evsn evsnVarBuild = anuaVar.build();
            evsnVarBuild.getClass();
            anub anubVar3 = (anub) evsnVarBuild;
            antzVar.copyOnWrite();
            anuc anucVar = (anuc) antzVar.instance;
            evtg evtgVar = anucVar.b;
            if (!evtgVar.c()) {
                anucVar.b = evsn.mutableCopy(evtgVar);
            }
            anucVar.b.add(anubVar3);
        }
        evsn evsnVarBuild2 = antzVar.build();
        evsnVarBuild2.getClass();
        brvpVar.m((anuc) evsnVarBuild2);
        brvpVar.x(ContactsContract.Contacts.isEnterpriseContactId(j2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void r(brvp brvpVar) {
        if (brvpVar.I != -1 && !cqjb.e().contains(Long.valueOf(brvpVar.I))) {
            brvpVar.l(-2L);
        } else if (brvpVar.Q == chpq.PROFILE_PEOPLE_SHARING_SOURCE) {
            brvpVar.l(-2L);
            brvpVar.D(null);
            brvpVar.k(null);
            brvpVar.W(0);
            brvpVar.p(-1L);
            brvpVar.u(null);
            brvpVar.t(null);
            brvpVar.G(chpq.PROFILE_UNSPECIFIED_SOURCE);
            brvpVar.n(null);
            brvpVar.m(null);
            brvpVar.x(false);
        } else {
            brvpVar.l(-2L);
            brvpVar.D(null);
            brvpVar.k(null);
            brvpVar.W(0);
            brvpVar.p(-1L);
            brvpVar.u(null);
            brvpVar.t(null);
            chpq chpqVar = chpq.PROFILE_UNSPECIFIED_SOURCE;
            brvpVar.G(chpqVar);
            brvpVar.K(chpqVar);
            brvpVar.n(null);
            brvpVar.N(null);
            brvpVar.m(null);
            brvpVar.x(false);
        }
        if (brvpVar.t != 2) {
            ((bbax) this.b.b()).c(brvpVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void s(int i, int i2) {
        ((ains) this.g.b()).f("Bugle.Recipient.Sync.Result.Count", i, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anzv
    public final eiju a(ekgb ekgbVar) {
        return auvw.c(this.h, fcyi.a, fdjz.a, new aoak(this, ekgbVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anzv
    public final eiju b(ekhx ekhxVar) {
        return auvw.c(this.h, fcyi.a, fdjz.a, new aoal(this, ekhxVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v9, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.anzv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ParticipantsTable.BindData bindData, fcxy fcxyVar) throws Throwable {
        aoaj aoajVar;
        Object obj;
        boolean z;
        ekgb ekgbVarA;
        List list;
        Object obj2;
        if (fcxyVar instanceof aoaj) {
            aoajVar = (aoaj) fcxyVar;
            int i = aoajVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                aoajVar.e = i - Integer.MIN_VALUE;
            } else {
                aoajVar = new aoaj(this, fcxyVar);
            }
        }
        Object objJ = aoajVar.c;
        Object obj3 = fcyl.a;
        int i2 = aoajVar.e;
        if (i2 == 0) {
            fctl.b(objJ);
            avdr avdrVar = (avdr) this.o.b();
            List listB = fcva.b(new Long(bindData.u()));
            obj = bindData;
            aoajVar.a = obj;
            aoajVar.e = 1;
            objJ = avdrVar.j(listB, aoajVar);
            if (objJ != obj3) {
            }
            return obj3;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                Object obj4 = aoajVar.a;
                fctl.b(objJ);
                obj = obj4;
                z = false;
                List list2 = (List) objJ;
                ekgbVarA = ekfv.a(list2);
                aoajVar.a = obj;
                aoajVar.b = list2;
                aoajVar.e = 3;
                if (n(this, ekgbVarA, null, aoajVar, 2) != obj3) {
                    list = list2;
                    obj2 = obj;
                    if (fcva.ay(list)) {
                    }
                }
                return obj3;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj5 = aoajVar.b;
            obj2 = aoajVar.a;
            fctl.b(objJ);
            z = false;
            list = obj5;
            if (fcva.ay(list)) {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleRecipientSync");
                ParticipantsTable.BindData bindData2 = (ParticipantsTable.BindData) obj2;
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/api/messaging/recipient/sync/RecipientContactDataServiceImpl", "syncParticipantFromContact", 238, "RecipientContactDataServiceImpl.kt")).C("syncParticipantFromContact: no changes made to participant %s when synced to contact %s", bindData2.R(), bindData2.u());
                return Boolean.valueOf(z);
            }
            ekrw ekrwVarH2 = a.h();
            ekrwVarH2.X(eksq.a, "BugleRecipientSync");
            ParticipantsTable.BindData bindData3 = (ParticipantsTable.BindData) obj2;
            ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/api/messaging/recipient/sync/RecipientContactDataServiceImpl", "syncParticipantFromContact", 229, "RecipientContactDataServiceImpl.kt")).C("syncParticipantFromContact: participant %s successfully synced to contact %s", bindData3.R(), bindData3.u());
            return true;
        }
        Object obj6 = aoajVar.a;
        fctl.b(objJ);
        obj = obj6;
        ArrayList arrayList = new ArrayList();
        for (Object obj7 : (Iterable) objJ) {
            if (fdbq.f(m((avdp) obj7), ((ParticipantsTable.BindData) obj).N())) {
                arrayList.add(obj7);
            }
        }
        z = false;
        avdp avdpVar = (avdp) fcva.P(arrayList);
        if (avdpVar == null) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleRecipientSync");
            ParticipantsTable.BindData bindData4 = (ParticipantsTable.BindData) obj;
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/api/messaging/recipient/sync/RecipientContactDataServiceImpl", "syncParticipantFromContact", 213, "RecipientContactDataServiceImpl.kt")).A("syncParticipantFromContact: CP2 contact id %s and destination not found for participant %s", bindData4.u(), bindData4.R());
            return false;
        }
        Map mapC = fcwa.c(new fcti(obj, avdpVar));
        aoad aoadVar = new aoad();
        aoajVar.a = obj;
        aoajVar.e = 2;
        objJ = j(mapC, aoadVar, aoajVar);
        if (objJ != obj3) {
            List list22 = (List) objJ;
            ekgbVarA = ekfv.a(list22);
            aoajVar.a = obj;
            aoajVar.b = list22;
            aoajVar.e = 3;
            if (n(this, ekgbVarA, null, aoajVar, 2) != obj3) {
            }
        }
        return obj3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:37:0x00d2 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:96:? */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x023f  */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean, int] */
    @Override // defpackage.anzv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(brvp brvpVar, int i) {
        alrj alrjVar;
        boolean z;
        Object obj;
        avdp avdpVar;
        boolean z2;
        int i2;
        brvpVar.getClass();
        String str = brvpVar.f;
        if (str == null || fdgn.H(str)) {
            return false;
        }
        aoad aoadVar = new aoad();
        alrj alrjVar2 = this.e;
        alqm alqmVarQ = alrjVar2.q(brvpVar.a());
        List listP = ((avdr) this.o.b()).p(alqmVarQ);
        long j = brvpVar.q;
        Long lValueOf = Long.valueOf(j);
        if (!listP.isEmpty()) {
            Iterator it = listP.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (!ContactsContract.Contacts.isEnterpriseContactId(((avdp) it.next()).b)) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : listP) {
                        if (!ContactsContract.Contacts.isEnterpriseContactId(((avdp) obj2).b)) {
                            arrayList.add(obj2);
                        }
                    }
                    listP = arrayList;
                }
            }
        }
        Iterator it2 = listP.iterator();
        if (it2.hasNext()) {
            Object next = it2.next();
            if (it2.hasNext()) {
                avdp avdpVar2 = (avdp) next;
                ?? Equals = alrjVar2.n(m(avdpVar2)).equals(alqmVarQ);
                long j2 = avdpVar2.b;
                lValueOf.getClass();
                int i3 = Equals;
                if (j2 == j) {
                    i3 = Equals + 2;
                }
                while (true) {
                    Object next2 = it2.next();
                    avdp avdpVar3 = (avdp) next2;
                    ?? Equals2 = alrjVar2.n(m(avdpVar3)).equals(alqmVarQ);
                    alrjVar = alrjVar2;
                    z = false;
                    long j3 = avdpVar3.b;
                    lValueOf.getClass();
                    int i4 = Equals2;
                    if (j3 == j) {
                        i4 = Equals2 + 2;
                    }
                    int i5 = i3 < i4 ? i4 : i3;
                    if (i3 < i4) {
                        next = next2;
                    }
                    if (!it2.hasNext()) {
                        break;
                    }
                    i3 = i5;
                    alrjVar2 = alrjVar;
                }
                obj = next;
                avdpVar = (avdp) obj;
                long j4 = brvpVar.q;
                if (avdpVar == null) {
                    boolean zF = fdbq.f(alrjVar.n(m(avdpVar)).l(), alqmVarQ.l());
                    String str2 = brvpVar.r;
                    if (str2 != null && str2.length() != 0 && !TextUtils.equals(brvpVar.r, avdpVar.c)) {
                        z = true;
                    }
                    if (zF || !z) {
                        ParticipantsTable.BindData bindDataA = brvpVar.a();
                        q(brvpVar, avdpVar, aoadVar);
                        boolean zF2 = fdbq.f(brvpVar.a(), bindDataA);
                        z2 = !zF2;
                        if (!zF2) {
                            int iE = aixq.e(((aixq) this.q.b()).c(alqmVarQ, alqmVarQ.A()));
                            int i6 = i - 1;
                            if (i6 != 1) {
                                i2 = 3;
                                if (i6 != 2) {
                                    if (i6 != 3) {
                                        i2 = 5;
                                        if (i6 != 4) {
                                            i2 = i6 != 5 ? 7 : 6;
                                        }
                                    } else {
                                        i2 = 4;
                                    }
                                }
                            } else {
                                i2 = 2;
                            }
                            ellg ellgVar = (ellg) ellh.a.createBuilder();
                            ellf ellfVar = ellf.BUGLE_CONTACTS_EVENT;
                            ellgVar.copyOnWrite();
                            ellh ellhVar = (ellh) ellgVar.instance;
                            ellhVar.j = ellfVar.f11do;
                            ellhVar.b |= 1;
                            emtq emtqVar = (emtq) emtt.a.createBuilder();
                            emtr emtrVar = (emtr) emts.a.createBuilder();
                            emtrVar.copyOnWrite();
                            emts emtsVar = (emts) emtrVar.instance;
                            emtsVar.c = iE - 1;
                            emtsVar.b |= 1;
                            emtrVar.copyOnWrite();
                            emts emtsVar2 = (emts) emtrVar.instance;
                            emtsVar2.d = i2 - 1;
                            emtsVar2.b = 2 | emtsVar2.b;
                            emts emtsVar3 = (emts) emtrVar.build();
                            emtqVar.copyOnWrite();
                            emtt emttVar = (emtt) emtqVar.instance;
                            emtsVar3.getClass();
                            emttVar.c = emtsVar3;
                            emttVar.b = 1;
                            emtt emttVar2 = (emtt) emtqVar.build();
                            ellgVar.copyOnWrite();
                            ellh ellhVar2 = (ellh) ellgVar.instance;
                            emttVar2.getClass();
                            ellhVar2.ay = emttVar2;
                            ellhVar2.d |= 4194304;
                            ((aimb) this.p.b()).a().j(ellgVar, aioj.LOG_SPEC_CONTACTS_SYNC_EVENTS);
                        }
                    } else {
                        r(brvpVar);
                        ekrw ekrwVarH = a.h();
                        ekrwVarH.X(eksq.a, "BugleRecipientSync");
                        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/api/messaging/recipient/sync/RecipientContactDataServiceImpl", "syncParticipantFromContactsInternal", 290, "RecipientContactDataServiceImpl.kt")).q("Matched a different contact, clear contact info");
                        aoadVar.a(1);
                        z2 = true;
                    }
                } else if (j4 == -2 || j4 == -4) {
                    z2 = z;
                } else {
                    r(brvpVar);
                    ekrw ekrwVarH2 = a.h();
                    ekrwVarH2.X(eksq.a, "BugleRecipientSync");
                    ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/api/messaging/recipient/sync/RecipientContactDataServiceImpl", "syncParticipantFromContactsInternal", 270, "RecipientContactDataServiceImpl.kt")).q("No matching contact, clear contact info");
                    if (j4 > -1) {
                        aoadVar.a(1);
                        k(1);
                    }
                    z2 = true;
                }
                if (z2) {
                    aoadVar.e = 1;
                }
                l(aoadVar);
                return z2;
            }
            alrjVar = alrjVar2;
            obj = next;
        } else {
            obj = null;
            alrjVar = alrjVar2;
        }
        z = false;
        avdpVar = (avdp) obj;
        long j42 = brvpVar.q;
        if (avdpVar == null) {
        }
        if (z2) {
        }
        l(aoadVar);
        return z2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(List list, fcxy fcxyVar) throws Throwable {
        aoae aoaeVar;
        fdci fdciVar;
        if (fcxyVar instanceof aoae) {
            aoaeVar = (aoae) fcxyVar;
            int i = aoaeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aoaeVar.c = i - Integer.MIN_VALUE;
            } else {
                aoaeVar = new aoae(this, fcxyVar);
            }
        }
        Object obj = aoaeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aoaeVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (((ParticipantsTable.BindData) obj2).m() == 2) {
                    arrayList.add(obj2);
                } else {
                    arrayList2.add(obj2);
                }
            }
            fcti fctiVar = new fcti(arrayList, arrayList2);
            final List list2 = (List) fctiVar.b;
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : list) {
                ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) obj3;
                if (bindData.v() == -1 || cqjb.e().contains(new Long(bindData.v()))) {
                    arrayList3.add(obj3);
                } else {
                    arrayList4.add(obj3);
                }
            }
            fcti fctiVar2 = new fcti(arrayList3, arrayList4);
            Object obj4 = fctiVar2.a;
            final List list3 = (List) fctiVar2.b;
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            for (Object obj5 : (List) obj4) {
                if (((ParticipantsTable.BindData) obj5).G() == chpq.PROFILE_PEOPLE_SHARING_SOURCE) {
                    arrayList5.add(obj5);
                } else {
                    arrayList6.add(obj5);
                }
            }
            fcti fctiVar3 = new fcti(arrayList5, arrayList6);
            final List list4 = (List) fctiVar3.a;
            final List list5 = (List) fctiVar3.b;
            final fdci fdciVar2 = new fdci();
            fdciVar2.a = new ArrayList();
            eiju eijuVarB = ((byeq) this.l.b()).b("RecipientContactDataServiceImpl#clearContactDataForParticipants", new Runnable() { // from class: aoab
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    fdci fdciVar3 = fdciVar2;
                    List list6 = (List) fdciVar3.a;
                    List list7 = list3;
                    ArrayList arrayList7 = new ArrayList(fcva.p(list7, 10));
                    Iterator it = list7.iterator();
                    while (it.hasNext()) {
                        arrayList7.add(((ParticipantsTable.BindData) it.next()).R());
                    }
                    ArrayList arrayList8 = new ArrayList(fcva.p(list7, 10));
                    Iterator it2 = list7.iterator();
                    while (it2.hasNext()) {
                        arrayList8.add(Long.valueOf(((ParticipantsTable.BindData) it2.next()).u()));
                    }
                    List list8 = list4;
                    aoan aoanVar = this;
                    list6.addAll(aoan.p(arrayList7, 1, ekfv.f(arrayList8)));
                    List list9 = (List) fdciVar3.a;
                    ArrayList arrayList9 = new ArrayList(fcva.p(list8, 10));
                    Iterator it3 = list8.iterator();
                    while (it3.hasNext()) {
                        arrayList9.add(((ParticipantsTable.BindData) it3.next()).R());
                    }
                    ArrayList arrayList10 = new ArrayList(fcva.p(list8, 10));
                    Iterator it4 = list8.iterator();
                    while (it4.hasNext()) {
                        arrayList10.add(Long.valueOf(((ParticipantsTable.BindData) it4.next()).u()));
                    }
                    List list10 = list5;
                    list9.addAll(aoan.p(arrayList9, 2, ekfv.f(arrayList10)));
                    List list11 = (List) fdciVar3.a;
                    ArrayList arrayList11 = new ArrayList(fcva.p(list10, 10));
                    Iterator it5 = list10.iterator();
                    while (it5.hasNext()) {
                        arrayList11.add(((ParticipantsTable.BindData) it5.next()).R());
                    }
                    ArrayList arrayList12 = new ArrayList(fcva.p(list10, 10));
                    Iterator it6 = list10.iterator();
                    while (it6.hasNext()) {
                        arrayList12.add(Long.valueOf(((ParticipantsTable.BindData) it6.next()).u()));
                    }
                    List list12 = list2;
                    list11.addAll(aoan.p(arrayList11, 3, ekfv.f(arrayList12)));
                    ArrayList<brvp> arrayList13 = new ArrayList(fcva.p(list12, 10));
                    Iterator it7 = list12.iterator();
                    while (it7.hasNext()) {
                        arrayList13.add(((ParticipantsTable.BindData) it7.next()).C());
                    }
                    ArrayList arrayList14 = new ArrayList(fcva.p(arrayList13, 10));
                    for (final brvp brvpVar : arrayList13) {
                        ((bbax) aoanVar.b.b()).c(brvpVar);
                        bsbs bsbsVarF = ParticipantsTable.f();
                        bsbsVarF.ap("updateContactInfo");
                        bsbsVarF.U(new Function() { // from class: anzw
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj6) {
                                bsbx bsbxVar = (bsbx) obj6;
                                bsbxVar.k(brvpVar.a);
                                return bsbxVar;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        bsbsVarF.k(brvpVar.t);
                        bsbsVarF.j(brvpVar.s);
                        bsbsVarF.s(brvpVar.u);
                        bsbsVarF.am();
                        arrayList14.add(Integer.valueOf(bsbsVarF.b().e()));
                    }
                }
            });
            eijuVarB.getClass();
            aoaeVar.d = fdciVar2;
            aoaeVar.c = 1;
            if (fdxs.c(eijuVarB, aoaeVar) == fcylVar) {
                return fcylVar;
            }
            fdciVar = fdciVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdciVar = aoaeVar.d;
            fctl.b(obj);
        }
        return fdciVar.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(Set set, fcxy fcxyVar) throws Throwable {
        aoaf aoafVar;
        if (fcxyVar instanceof aoaf) {
            aoafVar = (aoaf) fcxyVar;
            int i = aoafVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aoafVar.c = i - Integer.MIN_VALUE;
            } else {
                aoafVar = new aoaf(this, fcxyVar);
            }
        }
        Object objH = aoafVar.a;
        Object obj = fcyl.a;
        int i2 = aoafVar.c;
        if (i2 == 0) {
            fctl.b(objH);
            aoafVar.c = 1;
            objH = h(set, aoafVar);
            if (objH == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objH);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : (List) objH) {
            Long l = new Long(((ParticipantsTable.BindData) obj2).u());
            Object arrayList = linkedHashMap.get(l);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(l, arrayList);
            }
            ((List) arrayList).add(obj2);
        }
        return linkedHashMap;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:76:0x0026 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:80:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(ekgb ekgbVar, Map map, List list, fcxy fcxyVar) throws Throwable {
        aoag aoagVar;
        dzua dzuaVar;
        dzub dzubVarD;
        Throwable th;
        eieu eieuVar;
        Map map2;
        dzub dzubVar;
        dzua dzuaVar2;
        ?? r12;
        LinkedHashMap linkedHashMap;
        if (fcxyVar instanceof aoag) {
            aoagVar = (aoag) fcxyVar;
            int i = aoagVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                aoagVar.f = i - Integer.MIN_VALUE;
            } else {
                aoagVar = new aoag(this, fcxyVar);
            }
        }
        Object objC = aoagVar.d;
        fcyl fcylVar = fcyl.a;
        ?? r4 = aoagVar.f;
        int i2 = 10;
        ?? r6 = 1;
        try {
            if (r4 == 0) {
                fctl.b(objC);
                List listO = o(ekgbVar);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(listO, 10)), 16));
                for (Object obj : listO) {
                    linkedHashMap2.put(this.e.n(m((avdp) obj)), obj);
                }
                dzubVarD = ((dzuc) this.m.b()).d();
                dzuaVar = dzua.SUCCESS;
                try {
                    if (!eicg.b(aoagVar.u())) {
                        throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
                    }
                    eieu eieuVarH = eiiy.h("RecipientContactDataServiceImpl#matchRecipientsByContactDestination");
                    try {
                        eiju eijuVarT = ((awcm) this.n.b()).t(linkedHashMap2.keySet());
                        map2 = map;
                        aoagVar.a = map2;
                        List list2 = list;
                        aoagVar.b = list2;
                        aoagVar.c = linkedHashMap2;
                        aoagVar.g = dzubVarD;
                        aoagVar.h = dzuaVar;
                        aoagVar.i = eieuVarH;
                        aoagVar.f = 1;
                        objC = fdxs.c(eijuVarT, aoagVar);
                        if (objC == fcylVar) {
                            return fcylVar;
                        }
                        dzubVar = dzubVarD;
                        dzuaVar2 = dzuaVar;
                        eieuVar = eieuVarH;
                        linkedHashMap = linkedHashMap2;
                        r12 = list2;
                    } catch (Throwable th2) {
                        th = th2;
                        r6 = dzubVarD;
                        r4 = dzuaVar;
                        eieuVar = eieuVarH;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        dzuaVar = dzua.ERROR;
                        throw th;
                    } catch (Throwable th4) {
                        ((dzuc) this.m.b()).f(dzubVarD, d, null, dzuaVar);
                        throw th4;
                    }
                }
            } else {
                if (r4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eieuVar = aoagVar.i;
                dzuaVar2 = aoagVar.h;
                dzubVar = aoagVar.g;
                ?? r8 = aoagVar.c;
                Object obj2 = aoagVar.b;
                ?? r2 = aoagVar.a;
                try {
                    fctl.b(objC);
                    map2 = r2;
                    r12 = obj2;
                    dzuaVar2 = dzuaVar2;
                    dzubVar = dzubVar;
                    linkedHashMap = r8;
                } catch (Throwable th5) {
                    th = th5;
                    r4 = dzuaVar2;
                    r6 = dzubVar;
                    try {
                        throw th;
                    } catch (Throwable th6) {
                        fczl.a(eieuVar, th);
                        throw th6;
                    }
                }
            }
            Set<Map.Entry> setEntrySet = ((Map) objC).entrySet();
            ArrayList<fcti> arrayList = new ArrayList();
            for (Map.Entry entry : setEntrySet) {
                alqm alqmVar = (alqm) entry.getKey();
                List<ParticipantsTable.BindData> list3 = (List) entry.getValue();
                ArrayList arrayList2 = new ArrayList(fcva.p(list3, i2));
                for (ParticipantsTable.BindData bindData : list3) {
                    Object obj3 = linkedHashMap.get(alqmVar);
                    obj3.getClass();
                    arrayList2.add(new fcti(bindData, obj3));
                }
                fcva.y(arrayList, arrayList2);
                i2 = 10;
            }
            for (fcti fctiVar : arrayList) {
                ParticipantsTable.BindData bindData2 = (ParticipantsTable.BindData) fctiVar.a;
                avdp avdpVar = (avdp) fctiVar.b;
                if (bindData2.u() <= -1 || r12.contains(bindData2) || !ContactsContract.Contacts.isEnterpriseContactId(avdpVar.b) || ContactsContract.Contacts.isEnterpriseContactId(bindData2.u())) {
                    Map.EL.putIfAbsent(map2, bindData2, avdpVar);
                    r12.remove(bindData2);
                }
            }
            fczl.a(eieuVar, null);
            ((dzuc) this.m.b()).f(dzubVar, d, null, dzuaVar2);
            return fctx.a;
        } catch (Throwable th7) {
            th = th7;
            dzuaVar = r4;
            dzubVarD = r6;
            dzuaVar = dzua.ERROR;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(final Set set, fcxy fcxyVar) throws Throwable {
        aoah aoahVar;
        if (fcxyVar instanceof aoah) {
            aoahVar = (aoah) fcxyVar;
            int i = aoahVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aoahVar.c = i - Integer.MIN_VALUE;
            } else {
                aoahVar = new aoah(this, fcxyVar);
            }
        }
        Object objC = aoahVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aoahVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            bsbo bsboVarE = ParticipantsTable.e();
            bsboVarE.A("getRecipientsByContactIdsQuery");
            bsboVarE.h(new Function() { // from class: aoaa
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    bsbx bsbxVar = (bsbx) obj;
                    bsbxVar.getClass();
                    bsbxVar.v(-2);
                    bsbxVar.j(set);
                    return bsbxVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            eiju eijuVarX = bsboVarE.b().x();
            eijuVarX.getClass();
            aoahVar.c = 1;
            objC = fdxs.c(eijuVarX, aoahVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        return objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object i(final ekgb ekgbVar, final ekgb ekgbVar2, fcxy fcxyVar) {
        final ArrayList arrayList = new ArrayList();
        ((awlc) this.j.b()).d(new Consumer() { // from class: anzz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x002d */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v0, types: [ekgb, java.util.Collection] */
            /* JADX WARN: Type inference failed for: r1v1, types: [java.util.Collection] */
            /* JADX WARN: Type inference failed for: r1v4, types: [fcvo] */
            /* JADX WARN: Type inference failed for: r5v1, types: [aoaq, java.lang.Object] */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                ?? r5 = (aoaq) obj;
                r5.getClass();
                List list = arrayList;
                ?? r1 = ekgbVar;
                if (r1 != 0) {
                    list.add(r5.b(r1));
                }
                List list2 = ekgbVar2;
                if (list2 != null) {
                    list.add(r5.c());
                }
                if ((r1 == 0 || r1.isEmpty()) && (list2 == null || list2.isEmpty())) {
                    return;
                }
                if (r1 == 0) {
                    r1 = fcvo.a;
                }
                if (list2 == null) {
                    list2 = fcvo.a;
                }
                list.add(r5.a(ekfv.a(fcva.ah(r1, list2))));
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        ArrayList arrayList2 = new ArrayList(fcva.p(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(auvw.e((eiju) it.next()));
        }
        Object objA = fdii.a(arrayList2, fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(java.util.Map map, aoad aoadVar, fcxy fcxyVar) throws Throwable {
        aoam aoamVar;
        if (fcxyVar instanceof aoam) {
            aoamVar = (aoam) fcxyVar;
            int i = aoamVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aoamVar.c = i - Integer.MIN_VALUE;
            } else {
                aoamVar = new aoam(this, fcxyVar);
            }
        }
        Object objC = aoamVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aoamVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            Set<Map.Entry> setEntrySet = map.entrySet();
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : setEntrySet) {
                ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) entry.getKey();
                avdp avdpVar = (avdp) entry.getValue();
                brvp brvpVarC = bindData.C();
                q(brvpVarC, avdpVar, aoadVar);
                ParticipantsTable.BindData bindDataA = brvpVarC.a();
                bindDataA.getClass();
                if (true == fdbq.f(bindDataA, bindData)) {
                    bindDataA = null;
                }
                if (bindDataA != null) {
                    arrayList.add(bindDataA);
                }
            }
            final ekgb ekgbVarA = ekfv.a(arrayList);
            eiju eijuVarA = ((byeq) this.l.b()).a("RecipientContactDataServiceImpl#updateRecipientsContactData", new ejxr() { // from class: anzy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejxr
                public final Object get() {
                    ArrayList arrayList2 = new ArrayList();
                    for (final ParticipantsTable.BindData bindData2 : ekgbVarA) {
                        bindData2.getClass();
                        bsbs bsbsVarF = ParticipantsTable.f();
                        bsbsVarF.ap("RecipientContactDataService#updateRecipient");
                        bsbsVarF.U(new Function() { // from class: anzx
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                bsbx bsbxVar = (bsbx) obj;
                                bsbxVar.k(bindData2.R());
                                return bsbxVar;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        bsbsVarF.n(bindData2.u());
                        bsbsVarF.v(bindData2.Q());
                        bsbsVarF.t(bindData2.P());
                        bsbsVarF.F(bindData2.F());
                        bsbsVarF.M(bindData2.x());
                        Uri uriW = bindData2.w();
                        int iIntValue = ParticipantsTable.i().intValue();
                        int iIntValue2 = ParticipantsTable.i().intValue();
                        if (iIntValue2 < 59850) {
                            dqru.x("contact_photo_uri", iIntValue2);
                        }
                        if (iIntValue >= 59850) {
                            if (uriW == null) {
                                bsbsVarF.a.putNull("contact_photo_uri");
                            } else {
                                bsbsVarF.a.put("contact_photo_uri", uriW.toString());
                            }
                        }
                        bsbsVarF.j(bindData2.k());
                        bsbsVarF.s(bindData2.n());
                        bsbsVarF.J(bindData2.G());
                        bsbsVarF.l(bindData2.N());
                        bsbsVarF.B(bindData2.S());
                        anuc anucVarZ = bindData2.z();
                        int iIntValue3 = ParticipantsTable.i().intValue();
                        int iIntValue4 = ParticipantsTable.i().intValue();
                        if (iIntValue4 < 60070) {
                            dqru.x("contact_metadata", iIntValue4);
                        }
                        if (iIntValue3 >= 60070) {
                            if (anucVarZ == null) {
                                bsbsVarF.a.putNull("contact_metadata");
                            } else {
                                bsbsVarF.a.put("contact_metadata", anucVarZ.toByteArray());
                            }
                        }
                        if (((aqit) this.c.b()).a()) {
                            bsbsVarF.q(bindData2.v());
                        }
                        boolean Z = bindData2.Z();
                        int iIntValue5 = ParticipantsTable.i().intValue();
                        if (ParticipantsTable.i().intValue() >= 60640 && iIntValue5 >= 60640) {
                            bsbsVarF.a.put("is_enterprise_contact", Boolean.valueOf(Z));
                        }
                        bsbsVarF.am();
                        ekgb ekgbVarB = bsbsVarF.b().b();
                        ekgbVarB.getClass();
                        ParticipantsTable.BindData bindData3 = (ParticipantsTable.BindData) fcva.P(ekgbVarB);
                        if (bindData3 != null) {
                            arrayList2.add(bindData3);
                        }
                    }
                    return arrayList2;
                }
            });
            eijuVarA.getClass();
            aoamVar.c = 1;
            objC = fdxs.c(eijuVarA, aoamVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        return objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(int i) {
        fcsu fcsuVar = this.g;
        ((ains) fcsuVar.b()).e("Bugle.Recipient.Sync.RecipientsUnmatched.Count", i);
        crny crnyVar = (crny) this.i.b();
        if (crnyVar.h(crnyVar.c()).B()) {
            ((ains) fcsuVar.b()).e("Bugle.Recipient.Sync.RecipientsUnmatchedRoaming.Count", i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l(aoad aoadVar) {
        int i = aoadVar.d;
        if (i > 0) {
            s(5, i);
            if (aoadVar.d >= ((int) ((Number) this.k.b()).longValue())) {
                s(6, 1);
            }
        }
        int i2 = aoadVar.c;
        if (i2 > 0) {
            s(4, i2);
        }
        int i3 = aoadVar.a;
        if (i3 > 0) {
            s(3, i3);
        }
        int i4 = aoadVar.b;
        if (i4 > 0) {
            int i5 = ((aoadVar.c + aoadVar.a) + i4) - aoadVar.e;
            int i6 = i4 - i5;
            if (i6 > 0) {
                s(2, i6);
            }
            if (i5 > 0) {
                s(1, i5);
            }
        }
        int i7 = aoadVar.f;
        if (i7 > 0) {
            s(7, i7);
        }
        int i8 = aoadVar.g;
        if (i8 > 0) {
            s(8, i8);
        }
    }
}
