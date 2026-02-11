package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import j$.util.Collection;
import j$.util.DesugarCollections;
import j$.util.stream.Stream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxux implements dxui {
    private static final eksp a = eksp.c("GnpSdk");
    private final Context b;
    private final dxgy c;
    private final ejwi d;
    private final ejwi e;
    private final dxqw f;
    private final fcsu g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxux(Context context, dxgy dxgyVar, ejwi ejwiVar, ejwi ejwiVar2, dxqw dxqwVar, eosc eoscVar, fcsu fcsuVar) {
        context.getClass();
        eoscVar.getClass();
        fcsuVar.getClass();
        this.b = context;
        this.c = dxgyVar;
        this.d = ejwiVar;
        this.e = ejwiVar2;
        this.f = dxqwVar;
        this.g = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final evhe e() {
        List arrayList;
        List arrayList2;
        String str = "";
        evgs evgsVar = (evgs) evhe.a.createBuilder();
        evgsVar.getClass();
        Context context = this.b;
        float f = context.getResources().getDisplayMetrics().density;
        evgsVar.copyOnWrite();
        evhe evheVar = (evhe) evgsVar.instance;
        evheVar.b |= 1;
        evheVar.c = f;
        try {
            String str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            if (str2 != null) {
                str = str2;
            }
        } catch (PackageManager.NameNotFoundException e) {
            ((eksl) ((eksl) a.i()).g(e)).q("Couldn't get app version name.");
        }
        evgsVar.copyOnWrite();
        evhe evheVar2 = (evhe) evgsVar.instance;
        evheVar2.b |= 8;
        evheVar2.f = str;
        int i = Build.VERSION.SDK_INT;
        evgsVar.copyOnWrite();
        evhe evheVar3 = (evhe) evgsVar.instance;
        evheVar3.b |= 128;
        evheVar3.j = i;
        evgsVar.copyOnWrite();
        evhe evheVar4 = (evhe) evgsVar.instance;
        evheVar4.d = 3;
        evheVar4.b |= 2;
        evgsVar.copyOnWrite();
        evhe evheVar5 = (evhe) evgsVar.instance;
        evheVar5.b |= 4;
        evheVar5.e = "757365213";
        Context context2 = this.b;
        evgr evgrVar = new kwx(context2).i() ? evgr.ALLOWED : evgr.BANNED;
        evgrVar.getClass();
        evgsVar.copyOnWrite();
        evhe evheVar6 = (evhe) evgsVar.instance;
        evheVar6.o = evgrVar.d;
        evheVar6.b |= 1024;
        DesugarCollections.unmodifiableList(evheVar6.m).getClass();
        try {
            List listC = new kwx(context2).c();
            listC.getClass();
            arrayList = new ArrayList(fcva.p(listC, 10));
            Iterator it = listC.iterator();
            while (it.hasNext()) {
                NotificationChannel notificationChannelM = akc$$ExternalSyntheticApiModelOutline0.m(it.next());
                evgt evgtVar = (evgt) evgy.a.createBuilder();
                evgtVar.getClass();
                String id = notificationChannelM.getId();
                id.getClass();
                evgtVar.copyOnWrite();
                evgy evgyVar = (evgy) evgtVar.instance;
                evgyVar.b |= 1;
                evgyVar.c = id;
                int importance = notificationChannelM.getImportance();
                evgx evgxVar = importance != 0 ? importance != 1 ? importance != 2 ? importance != 3 ? importance != 4 ? importance != 5 ? evgx.IMPORTANCE_UNSPECIFIED : evgx.IMPORTANCE_MAX : evgx.IMPORTANCE_HIGH : evgx.IMPORTANCE_DEFAULT : evgx.IMPORTANCE_LOW : evgx.IMPORTANCE_MIN : evgx.IMPORTANCE_NONE;
                evgxVar.getClass();
                evgtVar.copyOnWrite();
                evgy evgyVar2 = (evgy) evgtVar.instance;
                evgyVar2.e = evgxVar.h;
                evgyVar2.b |= 4;
                evgv evgvVar = notificationChannelM.canShowBadge() ? evgv.TRUE : evgv.FALSE;
                evgvVar.getClass();
                evgtVar.copyOnWrite();
                evgy evgyVar3 = (evgy) evgtVar.instance;
                evgyVar3.f = evgvVar.d;
                evgyVar3.b |= 8;
                String group = notificationChannelM.getGroup();
                if (group != null && group.length() != 0) {
                    String group2 = notificationChannelM.getGroup();
                    group2.getClass();
                    evgtVar.copyOnWrite();
                    evgy evgyVar4 = (evgy) evgtVar.instance;
                    evgyVar4.b |= 2;
                    evgyVar4.d = group2;
                }
                evsn evsnVarBuild = evgtVar.build();
                evsnVarBuild.getClass();
                arrayList.add((evgy) evsnVarBuild);
            }
        } catch (NullPointerException e2) {
            ((eksl) ((eksl) a.j()).g(e2)).q("Failed to get notification channels from Android.");
            arrayList = fcvo.a;
        }
        evgsVar.copyOnWrite();
        evhe evheVar7 = (evhe) evgsVar.instance;
        evtg evtgVar = evheVar7.m;
        if (!evtgVar.c()) {
            evheVar7.m = evsn.mutableCopy(evtgVar);
        }
        evpz.addAll(arrayList, evheVar7.m);
        DesugarCollections.unmodifiableList(((evhe) evgsVar.instance).n).getClass();
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                List notificationChannelGroups = new kwx(this.b).d.getNotificationChannelGroups();
                notificationChannelGroups.getClass();
                arrayList2 = new ArrayList(fcva.p(notificationChannelGroups, 10));
                Iterator it2 = notificationChannelGroups.iterator();
                while (it2.hasNext()) {
                    NotificationChannelGroup notificationChannelGroupM = iy$$ExternalSyntheticApiModelOutline1.m(it2.next());
                    evgz evgzVar = (evgz) evhc.a.createBuilder();
                    evgzVar.getClass();
                    String id2 = notificationChannelGroupM.getId();
                    id2.getClass();
                    evgzVar.copyOnWrite();
                    evhc evhcVar = (evhc) evgzVar.instance;
                    evhcVar.b |= 1;
                    evhcVar.c = id2;
                    evhb evhbVar = notificationChannelGroupM.isBlocked() ? evhb.BANNED : evhb.ALLOWED;
                    evhbVar.getClass();
                    evgzVar.copyOnWrite();
                    evhc evhcVar2 = (evhc) evgzVar.instance;
                    evhcVar2.d = evhbVar.d;
                    evhcVar2.b |= 2;
                    evsn evsnVarBuild2 = evgzVar.build();
                    evsnVarBuild2.getClass();
                    arrayList2.add((evhc) evsnVarBuild2);
                }
            } catch (NullPointerException e3) {
                ((eksl) ((eksl) a.j()).g(e3)).q("Failed to get notification channel groups from Android.");
                arrayList2 = fcvo.a;
            }
        } else {
            arrayList2 = fcvo.a;
        }
        evgsVar.copyOnWrite();
        evhe evheVar8 = (evhe) evgsVar.instance;
        evtg evtgVar2 = evheVar8.n;
        if (!evtgVar2.c()) {
            evheVar8.n = evsn.mutableCopy(evtgVar2);
        }
        evpz.addAll(arrayList2, evheVar8.n);
        String str3 = ((dxgw) this.c).c;
        if (str3.length() != 0) {
            evgsVar.copyOnWrite();
            evhe evheVar9 = (evhe) evgsVar.instance;
            evheVar9.b |= 512;
            evheVar9.l = str3;
        }
        String str4 = Build.VERSION.RELEASE;
        if (str4 != null && str4.length() != 0) {
            String str5 = Build.VERSION.RELEASE;
            str5.getClass();
            evgsVar.copyOnWrite();
            evhe evheVar10 = (evhe) evgsVar.instance;
            evheVar10.b |= 16;
            evheVar10.g = str5;
        }
        String str6 = Build.ID;
        if (str6 != null && str6.length() != 0) {
            String str7 = Build.ID;
            str7.getClass();
            evgsVar.copyOnWrite();
            evhe evheVar11 = (evhe) evgsVar.instance;
            evheVar11.b |= 32;
            evheVar11.h = str7;
        }
        String str8 = Build.MODEL;
        if (str8 != null && str8.length() != 0) {
            String str9 = Build.MODEL;
            str9.getClass();
            evgsVar.copyOnWrite();
            evhe evheVar12 = (evhe) evgsVar.instance;
            evheVar12.b |= 64;
            evheVar12.i = str9;
        }
        String str10 = Build.MANUFACTURER;
        if (str10 != null && str10.length() != 0) {
            String str11 = Build.MANUFACTURER;
            str11.getClass();
            evgsVar.copyOnWrite();
            evhe evheVar13 = (evhe) evgsVar.instance;
            evheVar13.b |= 256;
            evheVar13.k = str11;
        }
        String strC = null;
        try {
            strC = devd.c(this.b.getContentResolver(), "device_country", null);
        } catch (SecurityException e4) {
            ((eksl) ((eksl) a.i()).g(e4)).q("Exception reading GServices 'device_country' key.");
        }
        if (strC != null && strC.length() != 0) {
            evgsVar.copyOnWrite();
            evhe evheVar14 = (evhe) evgsVar.instance;
            evheVar14.b |= 2048;
            evheVar14.p = strC;
        }
        Context context3 = this.b;
        evgp evgpVar = (evgp) dxus.a.fM(context3.getPackageManager().hasSystemFeature("org.chromium.arc") ? dxug.f : (dxuh.c() && context3.getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE")) ? dxug.e : (context3.getPackageManager().hasSystemFeature("com.google.android.tv") || context3.getPackageManager().hasSystemFeature("android.hardware.type.television") || context3.getPackageManager().hasSystemFeature("android.software.leanback")) ? dxug.b : context3.getPackageManager().hasSystemFeature("android.hardware.type.automotive") ? dxug.d : context3.getPackageManager().hasSystemFeature("android.hardware.type.watch") ? dxug.c : dxug.a);
        if (evgpVar != null) {
            evgsVar.copyOnWrite();
            evhe evheVar15 = (evhe) evgsVar.instance;
            evheVar15.s = evgpVar.g;
            evheVar15.b |= 16384;
        }
        evsn evsnVarBuild3 = evgsVar.build();
        evsnVarBuild3.getClass();
        return (evhe) evsnVarBuild3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final String f() {
        String languageTag = this.b.getResources().getConfiguration().getLocales().get(0).toLanguageTag();
        languageTag.getClass();
        return languageTag;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxui
    public final evdz a() {
        evhe evheVarE = e();
        evdt evdtVar = (evdt) evdz.a.createBuilder();
        evdtVar.getClass();
        String strF = f();
        evdtVar.copyOnWrite();
        evdz evdzVar = (evdz) evdtVar.instance;
        evdzVar.b |= 1;
        evdzVar.e = strF;
        String id = TimeZone.getDefault().getID();
        id.getClass();
        evdtVar.copyOnWrite();
        evdz evdzVar2 = (evdz) evdtVar.instance;
        evdzVar2.c = 4;
        evdzVar2.d = id;
        evdw evdwVar = (evdw) evdy.a.createBuilder();
        evdwVar.getClass();
        float f = evheVarE.c;
        evdwVar.copyOnWrite();
        evdy evdyVar = (evdy) evdwVar.instance;
        evdyVar.b |= 1;
        evdyVar.c = f;
        String str = evheVarE.f;
        str.getClass();
        evdwVar.copyOnWrite();
        evdy evdyVar2 = (evdy) evdwVar.instance;
        evdyVar2.b |= 8;
        evdyVar2.f = str;
        int i = evheVarE.j;
        evdwVar.copyOnWrite();
        evdy evdyVar3 = (evdy) evdwVar.instance;
        evdyVar3.b |= 128;
        evdyVar3.j = i;
        evdwVar.copyOnWrite();
        evdy evdyVar4 = (evdy) evdwVar.instance;
        evdyVar4.d = 3;
        evdyVar4.b |= 2;
        String str2 = evheVarE.e;
        str2.getClass();
        evdwVar.copyOnWrite();
        evdy evdyVar5 = (evdy) evdwVar.instance;
        evdyVar5.b |= 4;
        evdyVar5.e = str2;
        dxuj dxujVar = dxuj.a;
        evgr evgrVarB = evgr.b(evheVarE.o);
        if (evgrVarB == null) {
            evgrVarB = evgr.APP_BLOCK_STATE_UNKNOWN;
        }
        evdv evdvVar = (evdv) dxujVar.fM(evgrVarB);
        if (evdvVar != null) {
            evdwVar.copyOnWrite();
            evdy evdyVar6 = (evdy) evdwVar.instance;
            evdyVar6.n = evdvVar.d;
            evdyVar6.b |= 1024;
        }
        int i2 = (this.b.getResources().getConfiguration().uiMode & 48) != 32 ? 2 : 3;
        evdwVar.copyOnWrite();
        evdy evdyVar7 = (evdy) evdwVar.instance;
        evdyVar7.p = i2 - 1;
        evdyVar7.b |= 16384;
        String str3 = evheVarE.g;
        str3.getClass();
        if (str3.length() > 0) {
            String str4 = evheVarE.g;
            str4.getClass();
            evdwVar.copyOnWrite();
            evdy evdyVar8 = (evdy) evdwVar.instance;
            evdyVar8.b |= 16;
            evdyVar8.g = str4;
        }
        String str5 = evheVarE.h;
        str5.getClass();
        if (str5.length() > 0) {
            String str6 = evheVarE.h;
            str6.getClass();
            evdwVar.copyOnWrite();
            evdy evdyVar9 = (evdy) evdwVar.instance;
            evdyVar9.b = 32 | evdyVar9.b;
            evdyVar9.h = str6;
        }
        String str7 = evheVarE.i;
        str7.getClass();
        if (str7.length() > 0) {
            String str8 = evheVarE.i;
            str8.getClass();
            evdwVar.copyOnWrite();
            evdy evdyVar10 = (evdy) evdwVar.instance;
            evdyVar10.b |= 64;
            evdyVar10.i = str8;
        }
        String str9 = evheVarE.k;
        str9.getClass();
        if (str9.length() > 0) {
            String str10 = evheVarE.k;
            str10.getClass();
            evdwVar.copyOnWrite();
            evdy evdyVar11 = (evdy) evdwVar.instance;
            evdyVar11.b |= 256;
            evdyVar11.k = str10;
        }
        String str11 = evheVarE.p;
        str11.getClass();
        if (str11.length() > 0) {
            String str12 = evheVarE.p;
            str12.getClass();
            evdwVar.copyOnWrite();
            evdy evdyVar12 = (evdy) evdwVar.instance;
            evdyVar12.b |= 2048;
            evdyVar12.o = str12;
        }
        DesugarCollections.unmodifiableList(((evdy) evdwVar.instance).l).getClass();
        evtg<evgy> evtgVar = evheVarE.m;
        evtgVar.getClass();
        ArrayList arrayList = new ArrayList(fcva.p(evtgVar, 10));
        for (evgy evgyVar : evtgVar) {
            evca evcaVar = (evca) evcf.a.createBuilder();
            evcaVar.getClass();
            String str13 = evgyVar.c;
            str13.getClass();
            evcaVar.copyOnWrite();
            evcf evcfVar = (evcf) evcaVar.instance;
            evcfVar.b |= 1;
            evcfVar.c = str13;
            dxur dxurVar = dxur.a;
            evgx evgxVarB = evgx.b(evgyVar.e);
            if (evgxVarB == null) {
                evgxVarB = evgx.IMPORTANCE_UNSPECIFIED;
            }
            evce evceVar = (evce) dxurVar.fM(evgxVarB);
            if (evceVar != null) {
                evcaVar.copyOnWrite();
                evcf evcfVar2 = (evcf) evcaVar.instance;
                evcfVar2.e = evceVar.h;
                evcfVar2.b |= 4;
            }
            dxup dxupVar = dxup.a;
            evgv evgvVarB = evgv.b(evgyVar.f);
            if (evgvVarB == null) {
                evgvVarB = evgv.UNSPECIFIED;
            }
            evcc evccVar = (evcc) dxupVar.fM(evgvVarB);
            if (evccVar != null) {
                evcaVar.copyOnWrite();
                evcf evcfVar3 = (evcf) evcaVar.instance;
                evcfVar3.f = evccVar.d;
                evcfVar3.b |= 8;
            }
            String str14 = evgyVar.d;
            str14.getClass();
            if (str14.length() > 0) {
                String str15 = evgyVar.d;
                str15.getClass();
                evcaVar.copyOnWrite();
                evcf evcfVar4 = (evcf) evcaVar.instance;
                evcfVar4.b |= 2;
                evcfVar4.d = str15;
            }
            evsn evsnVarBuild = evcaVar.build();
            evsnVarBuild.getClass();
            arrayList.add((evcf) evsnVarBuild);
        }
        evdwVar.copyOnWrite();
        evdy evdyVar13 = (evdy) evdwVar.instance;
        evtg evtgVar2 = evdyVar13.l;
        if (!evtgVar2.c()) {
            evdyVar13.l = evsn.mutableCopy(evtgVar2);
        }
        evpz.addAll(arrayList, evdyVar13.l);
        DesugarCollections.unmodifiableList(((evdy) evdwVar.instance).m).getClass();
        evtg<evhc> evtgVar3 = evheVarE.n;
        evtgVar3.getClass();
        ArrayList arrayList2 = new ArrayList(fcva.p(evtgVar3, 10));
        for (evhc evhcVar : evtgVar3) {
            evbw evbwVar = (evbw) evbz.a.createBuilder();
            evbwVar.getClass();
            String str16 = evhcVar.c;
            str16.getClass();
            evbwVar.copyOnWrite();
            evbz evbzVar = (evbz) evbwVar.instance;
            evbzVar.b |= 1;
            evbzVar.c = str16;
            dxuq dxuqVar = dxuq.a;
            evhb evhbVarB = evhb.b(evhcVar.d);
            if (evhbVarB == null) {
                evhbVarB = evhb.CHANNEL_GROUP_UNKNOWN;
            }
            evby evbyVar = (evby) dxuqVar.fM(evhbVarB);
            if (evbyVar != null) {
                evbwVar.copyOnWrite();
                evbz evbzVar2 = (evbz) evbwVar.instance;
                evbzVar2.d = evbyVar.d;
                evbzVar2.b |= 2;
            }
            evsn evsnVarBuild2 = evbwVar.build();
            evsnVarBuild2.getClass();
            arrayList2.add((evbz) evsnVarBuild2);
        }
        evdwVar.copyOnWrite();
        evdy evdyVar14 = (evdy) evdwVar.instance;
        evtg evtgVar4 = evdyVar14.m;
        if (!evtgVar4.c()) {
            evdyVar14.m = evsn.mutableCopy(evtgVar4);
        }
        evpz.addAll(arrayList2, evdyVar14.m);
        evsn evsnVarBuild3 = evdwVar.build();
        evsnVarBuild3.getClass();
        evdtVar.copyOnWrite();
        evdz evdzVar3 = (evdz) evdtVar.instance;
        evdzVar3.f = (evdy) evsnVarBuild3;
        evdzVar3.b |= 2;
        evsn evsnVarBuild4 = evdtVar.build();
        evsnVarBuild4.getClass();
        return (evdz) evsnVarBuild4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0102, code lost:
    
        if (r15 != r1) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dxui
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(dxvi dxviVar, Set set, dxha dxhaVar, fcxy fcxyVar) throws Throwable {
        dxuu dxuuVar;
        ejwi ejwiVar;
        dxvi dxviVar2;
        evgn evgnVar;
        evjm evjmVar;
        if (fcxyVar instanceof dxuu) {
            dxuuVar = (dxuu) fcxyVar;
            int i = dxuuVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxuuVar.e = i - Integer.MIN_VALUE;
            } else {
                dxuuVar = new dxuu(this, fcxyVar);
            }
        }
        Object objC = dxuuVar.c;
        Object obj = fcyl.a;
        int i2 = dxuuVar.e;
        if (i2 == 0) {
            fctl.b(objC);
            evgn evgnVar2 = (evgn) evhf.a.createBuilder();
            String strF = f();
            evgnVar2.copyOnWrite();
            evhf evhfVar = (evhf) evgnVar2.instance;
            evhfVar.b |= 1;
            evhfVar.c = strF;
            String id = TimeZone.getDefault().getID();
            evgnVar2.copyOnWrite();
            evhf evhfVar2 = (evhf) evgnVar2.instance;
            id.getClass();
            evhfVar2.b |= 8;
            evhfVar2.e = id;
            evhe evheVarE = e();
            evgnVar2.copyOnWrite();
            evhf evhfVar3 = (evhf) evgnVar2.instance;
            evhfVar3.f = evheVarE;
            evhfVar3.b |= 32;
            if (dxhaVar.a()) {
                if (!((Boolean) this.g.b()).booleanValue()) {
                    throw new IllegalStateException("Registration data provider must be provided for GNP FCM registrations");
                }
                ejwiVar = this.d;
            } else {
                if (!dxhaVar.b()) {
                    throw new IllegalStateException("Unsupported targetType for RequestUtilImpl");
                }
                ejwiVar = this.e;
            }
            dxuuVar.a = dxviVar;
            dxuuVar.b = set;
            dxuuVar.f = evgnVar2;
            dxuuVar.g = (ejwt) ejwiVar;
            dxuuVar.e = 1;
            Object objD = d(ejwiVar, dxuuVar);
            if (objD != obj) {
                dxviVar2 = dxviVar;
                evgnVar = evgnVar2;
                objC = objD;
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            evgnVar = (evgn) dxuuVar.b;
            set = (Set) dxuuVar.a;
            fctl.b(objC);
            evqe evqeVar = (evqe) objC;
            if (evqeVar != null) {
                evgnVar.copyOnWrite();
                evhf evhfVar4 = (evhf) evgnVar.instance;
                evhf evhfVar5 = evhf.a;
                evhfVar4.g = evqeVar;
                evhfVar4.b |= 64;
            }
            boolean zContains = set.contains(dxwd.b);
            evhe evheVar = ((evhf) evgnVar.instance).f;
            if (evheVar == null) {
                evheVar = evhe.a;
            }
            evjm evjmVar2 = evheVar.q;
            if (evjmVar2 == null) {
                evjmVar2 = evjm.a;
            }
            evjl evjlVar = (evjl) evjmVar2.toBuilder();
            dxut.a(evjlVar, 2, zContains);
            evhe evheVar2 = ((evhf) evgnVar.instance).f;
            if (evheVar2 == null) {
                evheVar2 = evhe.a;
            }
            evgs evgsVar = (evgs) evheVar2.toBuilder();
            evgsVar.copyOnWrite();
            evhe evheVar3 = (evhe) evgsVar.instance;
            evjm evjmVar3 = (evjm) evjlVar.build();
            evjmVar3.getClass();
            evheVar3.q = evjmVar3;
            evheVar3.b |= 4096;
            evgnVar.copyOnWrite();
            evhf evhfVar6 = (evhf) evgnVar.instance;
            evhe evheVar4 = (evhe) evgsVar.build();
            evheVar4.getClass();
            evhfVar6.f = evheVar4;
            evhfVar6.b |= 32;
            boolean zContains2 = set.contains(dxwd.a);
            evhe evheVar5 = ((evhf) evgnVar.instance).f;
            if (evheVar5 == null) {
                evheVar5 = evhe.a;
            }
            evjm evjmVar4 = evheVar5.q;
            if (evjmVar4 == null) {
                evjmVar4 = evjm.a;
            }
            evjl evjlVar2 = (evjl) evjmVar4.toBuilder();
            dxut.a(evjlVar2, 3, !zContains2);
            evhe evheVar6 = ((evhf) evgnVar.instance).f;
            if (evheVar6 == null) {
                evheVar6 = evhe.a;
            }
            evgs evgsVar2 = (evgs) evheVar6.toBuilder();
            evgsVar2.copyOnWrite();
            evhe evheVar7 = (evhe) evgsVar2.instance;
            evjm evjmVar5 = (evjm) evjlVar2.build();
            evjmVar5.getClass();
            evheVar7.q = evjmVar5;
            evheVar7.b |= 4096;
            evgnVar.copyOnWrite();
            evhf evhfVar7 = (evhf) evgnVar.instance;
            evhe evheVar8 = (evhe) evgsVar2.build();
            evheVar8.getClass();
            evhfVar7.f = evheVar8;
            evhfVar7.b |= 32;
            evhe evheVar9 = ((evhf) evgnVar.instance).f;
            if (evheVar9 == null) {
                evheVar9 = evhe.a;
            }
            evsf builder = evheVar9.toBuilder();
            builder.getClass();
            dxqw dxqwVar = this.f;
            evgs evgsVar3 = (evgs) builder;
            Set set2 = (Set) ((eyig) dxqwVar.b).a;
            if (set2.isEmpty()) {
                evjmVar = evjm.a;
            } else {
                ArrayList arrayList = new ArrayList(set2.size());
                Iterator it = set2.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((evbs) it.next()).g));
                }
                evjl evjlVar3 = (evjl) evjm.a.createBuilder();
                Iterator it2 = arrayList.iterator();
                int iMax = 1;
                while (it2.hasNext()) {
                    iMax = Math.max((((Integer) it2.next()).intValue() / 64) + 1, iMax);
                }
                ArrayList arrayList2 = new ArrayList(iMax);
                arrayList2.addAll(Collections.nCopies(iMax, 0L));
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    int iIntValue = ((Integer) it3.next()).intValue();
                    int i3 = iIntValue / 64;
                    arrayList2.set(i3, Long.valueOf(((Long) arrayList2.get(i3)).longValue() | (1 << (iIntValue % 64))));
                }
                evjlVar3.a(arrayList2);
                evjmVar = (evjm) evjlVar3.build();
            }
            evjm evjmVar6 = ((evhe) evgsVar3.instance).q;
            if (evjmVar6 == null) {
                evjmVar6 = evjm.a;
            }
            ArrayList arrayList3 = new ArrayList();
            int iMax2 = Math.max(evjmVar.b.size(), evjmVar6.b.size());
            int i4 = 0;
            while (i4 < iMax2) {
                arrayList3.add(Long.valueOf((i4 < evjmVar.b.size() ? evjmVar.b.a(i4) : 0L) | (i4 < evjmVar6.b.size() ? evjmVar6.b.a(i4) : 0L)));
                i4++;
            }
            evjl evjlVar4 = (evjl) evjm.a.createBuilder();
            evjlVar4.a(arrayList3);
            evjm evjmVar7 = (evjm) evjlVar4.build();
            evgsVar3.copyOnWrite();
            evhe evheVar10 = (evhe) evgsVar3.instance;
            evjmVar7.getClass();
            evheVar10.q = evjmVar7;
            evheVar10.b |= 4096;
            evkb evkbVar = (evkb) evkc.a.createBuilder();
            Iterator it4 = ((Set) dxqwVar.c.b()).iterator();
            while (it4.hasNext()) {
                evkbVar.mergeFrom((evkb) it4.next());
            }
            Set set3 = (Set) ((eyig) dxqwVar.d).a;
            if (!set3.isEmpty()) {
                Stream map = Collection.EL.stream(set3).map(dxqw.a);
                int i5 = ekgb.d;
                Iterable iterable = (Iterable) map.collect(ekcv.a);
                evkbVar.copyOnWrite();
                evkc evkcVar = (evkc) evkbVar.instance;
                evsx evsxVar = evkcVar.e;
                if (!evsxVar.c()) {
                    evkcVar.e = evsn.mutableCopy(evsxVar);
                }
                Iterator it5 = iterable.iterator();
                while (it5.hasNext()) {
                    evkcVar.e.h(((evja) it5.next()).f);
                }
            }
            evkc evkcVar2 = (evkc) evkbVar.build();
            evgsVar3.copyOnWrite();
            evhe evheVar11 = (evhe) evgsVar3.instance;
            evkcVar2.getClass();
            evheVar11.r = evkcVar2;
            evheVar11.b |= 8192;
            evgnVar.copyOnWrite();
            evhf evhfVar8 = (evhf) evgnVar.instance;
            evhe evheVar12 = (evhe) evgsVar3.build();
            evheVar12.getClass();
            evhfVar8.f = evheVar12;
            evhfVar8.b |= 32;
            evsn evsnVarBuild = evgnVar.build();
            evsnVarBuild.getClass();
            return evsnVarBuild;
        }
        ejwi ejwiVar2 = dxuuVar.g;
        evgn evgnVar3 = dxuuVar.f;
        Set set4 = (Set) dxuuVar.b;
        dxviVar2 = (dxvi) dxuuVar.a;
        fctl.b(objC);
        ejwiVar = ejwiVar2;
        evgnVar = evgnVar3;
        set = set4;
        String str = (String) objC;
        if (str != null && str.length() != 0) {
            evgnVar.copyOnWrite();
            evhf evhfVar9 = (evhf) evgnVar.instance;
            evhf evhfVar10 = evhf.a;
            evhfVar9.b |= 4;
            evhfVar9.d = str;
        }
        dxuuVar.a = set;
        dxuuVar.b = evgnVar;
        dxuuVar.f = null;
        dxuuVar.g = null;
        dxuuVar.e = 2;
        objC = c(dxviVar2, ejwiVar, dxuuVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(dxvi dxviVar, ejwi ejwiVar, fcxy fcxyVar) throws Throwable {
        dxuw dxuwVar;
        if (fcxyVar instanceof dxuw) {
            dxuwVar = (dxuw) fcxyVar;
            int i = dxuwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxuwVar.c = i - Integer.MIN_VALUE;
            } else {
                dxuwVar = new dxuw(this, fcxyVar);
            }
        }
        Object obj = dxuwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dxuwVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                if (dxviVar.b()) {
                    return null;
                }
                Object obj2 = ((ejwt) ejwiVar).a;
                dxuwVar.c = 1;
                if (fcylVar == null) {
                    return null;
                }
                obj = null;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
            }
            return (evqe) obj;
        } catch (Exception e) {
            ((eksl) ((eksl) a.i()).g(e)).q("Failed getting device payload");
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(ejwi ejwiVar, fcxy fcxyVar) throws Throwable {
        dxuv dxuvVar;
        if (fcxyVar instanceof dxuv) {
            dxuvVar = (dxuv) fcxyVar;
            int i = dxuvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxuvVar.c = i - Integer.MIN_VALUE;
            } else {
                dxuvVar = new dxuv(this, fcxyVar);
            }
        }
        Object obj = dxuvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dxuvVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                Object obj2 = ((ejwt) ejwiVar).a;
                dxuvVar.c = 1;
                if (fcylVar == null) {
                    return null;
                }
                obj = null;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
            }
            return (String) obj;
        } catch (Exception e) {
            ((eksl) ((eksl) a.i()).g(e)).q("Failed getting language code");
            return null;
        }
    }
}
