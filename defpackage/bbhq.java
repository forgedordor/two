package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import com.google.android.apps.messaging.R;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import j$.util.Collection;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bbhq implements bbhl {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/database/create/shortcuts/ClearShortcutsOnDatabaseCreatedListener");
    public final Context b;
    public final fcsu c;
    private final fcsu d;
    private final eosc e;
    private final eosc f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bbhq(Context context, fcsu fcsuVar, eosc eoscVar, eosc eoscVar2, fcsu fcsuVar2) {
        this.b = context;
        this.d = fcsuVar;
        this.e = eoscVar;
        this.f = eoscVar2;
        this.c = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bbhl
    public final void a(dqsy dqsyVar) {
        if (((dqom) ((bwzy) dqsyVar).e).b.equals("$primary")) {
            auvh.e(eijx.f(new Runnable() { // from class: bbhm
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX WARN: Removed duplicated region for block: B:29:0x013f  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    kxa[] kxaVarArr;
                    String string;
                    kxx kxxVar;
                    ekrw ekrwVarH = bbhq.a.h();
                    ekrz ekrzVar = eksq.a;
                    ekrwVarH.X(ekrzVar, "BugleShortcuts");
                    ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/datamodel/database/create/shortcuts/ClearShortcutsOnDatabaseCreatedListener", "clearShortcuts", 98, "ClearShortcutsOnDatabaseCreatedListener.java")).q("Clearing shortcuts for DB recreation");
                    int i = kyg.a;
                    bbhq bbhqVar = this.a;
                    Context context = bbhqVar.b;
                    List dynamicShortcuts = kyg$$ExternalSyntheticApiModelOutline0.m578m(context.getSystemService(kyg$$ExternalSyntheticApiModelOutline0.m())).getDynamicShortcuts();
                    ArrayList arrayList = new ArrayList(dynamicShortcuts.size());
                    Iterator it = dynamicShortcuts.iterator();
                    while (it.hasNext()) {
                        ShortcutInfo shortcutInfoM = kyg$$ExternalSyntheticApiModelOutline0.m(it.next());
                        kyd kydVar = new kyd();
                        kydVar.a = context;
                        kydVar.b = shortcutInfoM.getId();
                        shortcutInfoM.getPackage();
                        Intent[] intents = shortcutInfoM.getIntents();
                        kydVar.c = (Intent[]) Arrays.copyOf(intents, intents.length);
                        kydVar.d = shortcutInfoM.getActivity();
                        kydVar.e = shortcutInfoM.getShortLabel();
                        kydVar.f = shortcutInfoM.getLongLabel();
                        kydVar.g = shortcutInfoM.getDisabledMessage();
                        if (Build.VERSION.SDK_INT >= 28) {
                            shortcutInfoM.getDisabledReason();
                        } else {
                            shortcutInfoM.isEnabled();
                        }
                        kydVar.j = shortcutInfoM.getCategories();
                        PersistableBundle extras = shortcutInfoM.getExtras();
                        if (extras == null || !extras.containsKey("extraPersonCount")) {
                            kxaVarArr = null;
                        } else {
                            int i2 = extras.getInt("extraPersonCount");
                            kxaVarArr = new kxa[i2];
                            int i3 = 0;
                            while (i3 < i2) {
                                StringBuilder sb = new StringBuilder("extraPerson_");
                                int i4 = i3 + 1;
                                sb.append(i4);
                                PersistableBundle persistableBundle = extras.getPersistableBundle(sb.toString());
                                kwz kwzVar = new kwz();
                                kwzVar.a = persistableBundle.getString("name");
                                kwzVar.c = persistableBundle.getString(ConversationSuggestion.SUGGESTION_PROPERTY_WEB_URI);
                                kwzVar.d = persistableBundle.getString("key");
                                kwzVar.e = persistableBundle.getBoolean("isBot");
                                kwzVar.f = persistableBundle.getBoolean("isImportant");
                                kxaVarArr[i3] = new kxa(kwzVar);
                                i3 = i4;
                            }
                        }
                        kydVar.i = kxaVarArr;
                        shortcutInfoM.getUserHandle();
                        shortcutInfoM.getLastChangedTimestamp();
                        if (Build.VERSION.SDK_INT >= 30) {
                            shortcutInfoM.isCached();
                        }
                        shortcutInfoM.isDynamic();
                        shortcutInfoM.isPinned();
                        shortcutInfoM.isDeclaredInManifest();
                        shortcutInfoM.isImmutable();
                        shortcutInfoM.isEnabled();
                        shortcutInfoM.hasKeyFieldsOnly();
                        if (Build.VERSION.SDK_INT >= 29) {
                            kxxVar = shortcutInfoM.getLocusId() == null ? null : kxx.a(shortcutInfoM.getLocusId());
                        } else {
                            PersistableBundle extras2 = shortcutInfoM.getExtras();
                            if (extras2 != null && (string = extras2.getString("extraLocusId")) != null) {
                                kxxVar = new kxx(string);
                            }
                        }
                        kydVar.k = kxxVar;
                        kydVar.m = shortcutInfoM.getRank();
                        kydVar.n = shortcutInfoM.getExtras();
                        kyc.a(kydVar, null, null);
                        arrayList.add(kydVar);
                    }
                    kyg$$ExternalSyntheticApiModelOutline0.m578m(context.getSystemService(kyg$$ExternalSyntheticApiModelOutline0.m())).disableShortcuts((List) Collection.EL.stream(arrayList).map(new Function() { // from class: bbho
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return ((kyd) obj).b;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }).collect(Collectors.toCollection(new Supplier() { // from class: bbhp
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            return new ArrayList();
                        }
                    })), context.getString(R.string.shortcut_disabled_for_db_recreate_text));
                    kyg.a(context).b();
                    Iterator it2 = kyg.b(context).iterator();
                    if (it2.hasNext()) {
                        throw null;
                    }
                    boolean z = craf.d;
                    if (z) {
                        kyg.e(context, (List) Collection.EL.stream(kyg.c(context, 8)).map(new Function() { // from class: bbho
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                return ((kyd) obj).b;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }).collect(Collectors.toCollection(new Supplier() { // from class: bbhp
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Supplier
                            public final Object get() {
                                return new ArrayList();
                            }
                        })));
                    }
                    kyg$$ExternalSyntheticApiModelOutline0.m578m(context.getSystemService(kyg$$ExternalSyntheticApiModelOutline0.m())).removeAllDynamicShortcuts();
                    kyg.a(context).a();
                    Iterator it3 = kyg.b(context).iterator();
                    if (it3.hasNext()) {
                        throw null;
                    }
                    if (z) {
                        cgkb cgkbVar = (cgkb) bbhqVar.c.b();
                        List list = (List) Collection.EL.stream(cgkbVar.b.c()).filter(new Predicate() { // from class: cgjx
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Predicate and(Predicate predicate) {
                                return Predicate$CC.$default$and(this, predicate);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Predicate
                            /* renamed from: negate */
                            public final /* synthetic */ Predicate mo538negate() {
                                return Predicate$CC.$default$negate(this);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Predicate or(Predicate predicate) {
                                return Predicate$CC.$default$or(this, predicate);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Predicate
                            public final boolean test(Object obj) {
                                return !TextUtils.isEmpty(akc$$ExternalSyntheticApiModelOutline0.m(obj).getConversationId());
                            }
                        }).collect(Collectors.toCollection(new cgju()));
                        ekrw ekrwVarH2 = cgkb.a.h();
                        ekrwVarH2.X(ekrzVar, "BugleNotifications");
                        ((ekrd) ((ekrd) ekrwVarH2).h("com/google/android/apps/messaging/shared/notification2o/NotificationChannelManager", "clearConversationChannels", 228, "NotificationChannelManager.java")).q("Deleting conversation notification channels");
                        Iterator it4 = list.iterator();
                        while (it4.hasNext()) {
                            cgkbVar.j(akc$$ExternalSyntheticApiModelOutline0.m(it4.next()).getId());
                        }
                    }
                }
            }, this.f).e(Exception.class, new ejvr() { // from class: bbhn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    ekrw ekrwVarJ = bbhq.a.j();
                    ekrwVarJ.X(eksq.a, "BugleShortcuts");
                    ((ekrd) ((ekrd) ((ekrd) ekrwVarJ).g((Exception) obj)).h("com/google/android/apps/messaging/shared/datamodel/database/create/shortcuts/ClearShortcutsOnDatabaseCreatedListener", "onDatabaseCreated", 89, "ClearShortcutsOnDatabaseCreatedListener.java")).q("Error clearing shortcuts and notification channels on DB recreation");
                    return null;
                }
            }, this.e));
            ((ains) this.d.b()).c("Bugle.Shortcuts.ShortcutsCleared.Count");
        }
    }
}
