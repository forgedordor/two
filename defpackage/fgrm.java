package defpackage;

import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgrm extends fgrs {
    public static final fguu a = new fgus(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_TITLE);
    public fgrl b;
    public fgsk c;
    public int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgrm(String str) {
        super(fgsl.b("#root", fgsj.a), str);
        this.b = new fgrl();
        this.d = 1;
        this.c = fgsk.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgrs, defpackage.fgry
    public final String a() {
        return "#document";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c()Lfgry; */
    /* JADX DEBUG: Method merged with bridge method: clone()Ljava/lang/Object; */
    /* JADX DEBUG: Method merged with bridge method: i()Lfgrs; */
    @Override // defpackage.fgrs
    /* renamed from: h, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final fgrm c() {
        fgrm fgrmVar = (fgrm) super.c();
        fgrmVar.b = this.b.clone();
        return fgrmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgry
    public final String hQ() {
        StringBuilder sbE = fgre.e();
        int size = this.g.size();
        for (int i = 0; i < size; i++) {
            ((fgry) this.g.get(i)).S(sbE);
        }
        String strC = fgre.c(sbE);
        boolean z = fgrz.a(this).c;
        return strC.trim();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fgrs j() {
        for (fgrs fgrsVar : t()) {
            if (fgrsVar.n().equals("html")) {
                return fgrsVar;
            }
        }
        return w("html");
    }
}
