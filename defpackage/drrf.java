package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.AppCompatImageView;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.apps.messaging.R;
import com.google.android.libraries.inputmethod.emoji.view.EmojiView;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class drrf extends FrameLayout {
    private static final ekrg l = ekrg.c("com/google/android/libraries/inputmethod/emoji/picker/EmojiPickerPopupView");
    private static final eona m = eona.c(R.style.EmojiSkintoneSelectorLight, R.style.EmojiSkintoneSelectorMediumLight, R.style.EmojiSkintoneSelectorMedium, R.style.EmojiSkintoneSelectorMediumDark, R.style.EmojiSkintoneSelectorDark);
    private static final ekgp n;
    private static final ekhx o;
    private static final int[][] p;
    private static final eona q;
    private static final String[][] r;
    public final AtomicReference a;
    public FrameLayout b;
    public LinearLayout c;
    public LinearLayout d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public boolean j;
    public int k;
    private final drti s;
    private View.OnClickListener t;
    private ekgb u;
    private int v;
    private final String w;
    private CharSequence x;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        ekgi ekgiVar = new ekgi();
        ekgiVar.i("🤝", eona.b(R.drawable.handshake_skintone_shadow, R.drawable.handshake_shadow_skintone));
        ekgiVar.i("👭", eona.b(R.drawable.holding_women_skintone_shadow, R.drawable.holding_women_shadow_skintone));
        ekgiVar.i("👫", eona.b(R.drawable.holding_woman_man_skintone_shadow, R.drawable.holding_woman_man_shadow_skintone));
        ekgiVar.i("👬", eona.b(R.drawable.holding_men_skintone_shadow, R.drawable.holding_men_shadow_skintone));
        ekgiVar.i("🧑\u200d🤝\u200d🧑", eona.b(R.drawable.holding_people_skintone_shadow, R.drawable.holding_people_shadow_skintone));
        ekgiVar.i("💏", eona.b(R.drawable.kiss_people_skintone_shadow, R.drawable.kiss_people_shadow_skintone));
        ekgiVar.i("👩\u200d❤️\u200d💋\u200d👨", eona.b(R.drawable.kiss_woman_man_skintone_shadow, R.drawable.kiss_woman_man_shadow_skintone));
        ekgiVar.i("👨\u200d❤️\u200d💋\u200d👨", eona.b(R.drawable.kiss_men_skintone_shadow, R.drawable.kiss_men_shadow_skintone));
        ekgiVar.i("👩\u200d❤️\u200d💋\u200d👩", eona.b(R.drawable.kiss_women_skintone_shadow, R.drawable.kiss_women_shadow_skintone));
        ekgiVar.i("💑", eona.b(R.drawable.couple_heart_people_skintone_shadow, R.drawable.couple_heart_people_shadow_skintone));
        ekgiVar.i("👩\u200d❤️\u200d👨", eona.b(R.drawable.couple_heart_woman_man_skintone_shadow, R.drawable.couple_heart_woman_man_shadow_skintone));
        ekgiVar.i("👨\u200d❤️\u200d👨", eona.b(R.drawable.couple_heart_men_skintone_shadow, R.drawable.couple_heart_men_shadow_skintone));
        ekgiVar.i("👩\u200d❤️\u200d👩", eona.b(R.drawable.couple_heart_women_skintone_shadow, R.drawable.couple_heart_women_shadow_skintone));
        n = ekgiVar.c();
        o = new ekph("👪");
        p = new int[][]{new int[]{0, 2, 3, 4, 5, 6}, new int[]{0, 7, 8, 9, 10, 11}, new int[]{0, 12, 13, 14, 15, 16}, new int[]{0, 17, 18, 19, 20, 21}, new int[]{1, 22, 23, 24, 25, 26}};
        q = eona.c(R.string.emoji_skin_tone_light_content_desc, R.string.emoji_skin_tone_medium_light_content_desc, R.string.emoji_skin_tone_medium_content_desc, R.string.emoji_skin_tone_medium_dark_content_desc, R.string.emoji_skin_tone_dark_content_desc);
        r = new String[][]{new String[]{"light_shadow", "medium_light_shadow", "medium_shadow", "medium_dark_shadow", "dark_shadow"}, new String[]{"shadow_light", "shadow_medium_light", "shadow_medium", "shadow_medium_dark", "shadow_dark"}};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v4, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r5v15, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r6v16, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public drrf(Context context, ekgb ekgbVar, View.OnClickListener onClickListener, int i, int i2, float f, drti drtiVar, CharSequence charSequence) throws Throwable {
        Throwable th;
        final int i3;
        super(context);
        this.a = new AtomicReference();
        char c = 65535;
        this.h = -1;
        this.i = -1;
        Throwable th2 = null;
        this.x = null;
        this.b = (FrameLayout) inflate(context, R.layout.emoji_picker_popup_view_holder, null);
        this.c = (LinearLayout) inflate(context, R.layout.emoji_picker_popup_view_holder_inner, null);
        this.v = i;
        this.g = i2;
        this.t = onClickListener;
        this.u = ekgbVar;
        this.s = drtiVar;
        String str = drtiVar.b;
        this.w = str;
        this.x = charSequence;
        int size = ekgbVar.size();
        int i4 = 2;
        int i5 = 4;
        int i6 = 26;
        if (size != 26) {
            if (size == 26) {
                i6 = size;
            } else if (o.contains(ekgbVar.get(0))) {
                int[][] iArr = p;
                int length = iArr.length;
                this.f = 5;
                this.e = iArr[0].length;
                this.k = 2;
            }
            if (i6 != 36) {
                this.f = 3;
                this.e = 6;
                this.k = 4;
            } else {
                int i7 = i6 % 6 == 0 ? i6 / 6 : (i6 / 6) + 1;
                this.f = i7;
                this.e = i7 != 1 ? 6 : i6;
                this.k = 1;
            }
        } else if (n.containsKey(ekgbVar.get(0))) {
            String[][] strArr = r;
            int length2 = strArr.length;
            this.f = 2;
            this.e = strArr[0].length;
            this.k = 3;
        } else {
            size = 26;
            if (size == 26) {
            }
            if (i6 != 36) {
            }
        }
        int iIndexOf = ekgbVar.indexOf(str);
        if (iIndexOf > 0) {
            this.h = (iIndexOf - 1) / this.e;
            this.i = (iIndexOf - (r4 * r7)) - 1;
        }
        if (this.k == 4) {
            this.j = true;
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(17);
            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            inflate(getContext(), R.layout.emoji_picker_popup_bidirectional, linearLayout);
            this.c.addView(linearLayout);
            AppCompatImageView appCompatImageView = (AppCompatImageView) linearLayout.findViewById(R.id.emoji_picker_popup_bidirectional_icon);
            h(appCompatImageView);
            appCompatImageView.setOnClickListener(new drre(this, context));
        }
        int i8 = 0;
        while (i8 < this.f) {
            final LinearLayout linearLayout2 = new LinearLayout(context);
            linearLayout2.setOrientation(0);
            linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            final int i9 = 0;
            while (i9 < this.e) {
                int i10 = this.k;
                char c2 = c;
                int i11 = i10 - 1;
                if (i10 == 0) {
                    throw th2;
                }
                if (i11 == 1) {
                    th = th2;
                    int[][] iArr2 = p;
                    Context context2 = getContext();
                    int i12 = iArr2[i8][i9];
                    if (i12 == 0) {
                        inflate(context2, R.layout.emoji_picker_popup_view, linearLayout2);
                        EmojiView emojiView = (EmojiView) linearLayout2.getChildAt(i9);
                        h(emojiView);
                        emojiView.setVisibility(i5);
                    } else if (i12 > 0) {
                        inflate(context2, R.layout.emoji_picker_popup_view, linearLayout2);
                        EmojiView emojiView2 = (EmojiView) linearLayout2.getChildAt(i9);
                        h(emojiView2);
                        i(emojiView2, (String) this.u.get(iArr2[i8][i9] - 1));
                    } else {
                        ((ekrd) l.a(drub.a).h("com/google/android/libraries/inputmethod/emoji/picker/EmojiPickerPopupView", "processSquareLayoutStrategy", 532, "EmojiPickerPopupView.java")).q("No negative value should be assigned in square layout strategy");
                    }
                } else if (i11 == i4) {
                    th = th2;
                    Context context3 = getContext();
                    inflate(context3, R.layout.emoji_picker_popup_image_view, linearLayout2);
                    ImageView imageView = (ImageView) linearLayout2.getChildAt(i9);
                    h(imageView);
                    imageView.setImageDrawable(e(context3, i8, i9));
                    imageView.setClickable(true);
                    imageView.setContentDescription(f(context3, i8, i9));
                    if (!l() || i8 != 0) {
                        i3 = i8;
                    } else if (this.h != i9) {
                        i3 = 0;
                    } else {
                        i3 = 0;
                        imageView.setSelected(true);
                        imageView.setClickable(false);
                        imageView.setOnClickListener(new View.OnClickListener() { // from class: drrd
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) throws Resources.NotFoundException {
                                View childAt;
                                drrf drrfVar = this.a;
                                LinearLayout linearLayout3 = linearLayout2;
                                int i13 = i9;
                                if (i3 == 0) {
                                    childAt = linearLayout3.getChildAt(drrfVar.h);
                                    drrfVar.h = i13;
                                } else {
                                    childAt = linearLayout3.getChildAt(drrfVar.i);
                                    drrfVar.i = i13;
                                }
                                if (childAt != null) {
                                    childAt.setSelected(false);
                                    childAt.setClickable(true);
                                }
                                view.setClickable(false);
                                view.setSelected(true);
                                drrfVar.c(drrfVar.d);
                            }
                        });
                    }
                    if (m() && i3 == 1 && this.i == i9) {
                        imageView.setSelected(true);
                        imageView.setClickable(false);
                    }
                    imageView.setOnClickListener(new View.OnClickListener() { // from class: drrd
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) throws Resources.NotFoundException {
                            View childAt;
                            drrf drrfVar = this.a;
                            LinearLayout linearLayout3 = linearLayout2;
                            int i13 = i9;
                            if (i3 == 0) {
                                childAt = linearLayout3.getChildAt(drrfVar.h);
                                drrfVar.h = i13;
                            } else {
                                childAt = linearLayout3.getChildAt(drrfVar.i);
                                drrfVar.i = i13;
                            }
                            if (childAt != null) {
                                childAt.setSelected(false);
                                childAt.setClickable(true);
                            }
                            view.setClickable(false);
                            view.setSelected(true);
                            drrfVar.c(drrfVar.d);
                        }
                    });
                } else if (i11 != 3) {
                    inflate(getContext(), R.layout.emoji_picker_popup_view, linearLayout2);
                    EmojiView emojiView3 = (EmojiView) linearLayout2.getChildAt(i9);
                    int i13 = (this.e * i8) + i9;
                    th = th2;
                    if (i13 >= this.u.size()) {
                        emojiView3.setVisibility(i5);
                    } else {
                        i(emojiView3, (String) this.u.get(i13));
                    }
                    h(emojiView3);
                } else {
                    th = th2;
                    b(i8, i9, this.j, linearLayout2);
                }
                i9++;
                c = c2;
                th2 = th;
                i4 = 2;
                i5 = 4;
            }
            this.c.addView(linearLayout2);
            i8++;
            c = c;
            i4 = 2;
            i5 = 4;
        }
        if (this.k == 3) {
            LinearLayout linearLayout3 = new LinearLayout(context);
            this.d = linearLayout3;
            linearLayout3.setOrientation(0);
            this.d.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            LinearLayout linearLayout4 = this.d;
            inflate(getContext(), R.layout.emoji_picker_popup_view, linearLayout4);
            EmojiView emojiView4 = (EmojiView) linearLayout4.getChildAt(0);
            g(emojiView4);
            i(emojiView4, (String) this.u.get(0));
            c(linearLayout4);
            this.c.addView(this.d);
        }
        k(this.c, f);
        this.b.addView(this.c);
        k(this.b, f);
        super.addView(this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int d(boolean z, int i, int i2) {
        return i2 == -1 ? R.string.emoji_skin_tone_shadow_content_desc : z ? i == 0 ? q.a(i2) : R.string.emoji_skin_tone_shadow_content_desc : i != 0 ? q.a(i2) : R.string.emoji_skin_tone_shadow_content_desc;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Drawable e(Context context, int i, int i2) {
        eona eonaVar = (eona) n.get(this.u.get(0));
        if (eonaVar == null) {
            return null;
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, m.a(i2));
        Resources resources = getResources();
        int iA = eonaVar.a(i);
        Resources.Theme theme = contextThemeWrapper.getTheme();
        WeakHashMap weakHashMap = kyy.a;
        return resources.getDrawable(iA, theme);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String f(Context context, int i, int i2) {
        return context.getString(R.string.emoji_variant_content_desc_template, context.getString(d(true, i, i2)), context.getString(d(false, i, i2)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void g(View view) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = (this.v * this.e) / 2;
        layoutParams.height = this.g;
        view.setLayoutParams(layoutParams);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void h(View view) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = this.v;
        layoutParams.height = this.g;
        view.setLayoutParams(layoutParams);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void i(EmojiView emojiView, String str) {
        emojiView.setClickable(true);
        drth drthVarA = drti.a();
        drthVarA.d(str);
        drti drtiVar = this.s;
        drthVarA.b(drtiVar.d);
        drthVarA.g(drtiVar.c);
        drthVarA.c(drtiVar.e);
        int i = ekgb.d;
        drthVarA.h(ekoe.a);
        drthVarA.e(true);
        drst drstVar = new drst(drthVarA.a());
        CharSequence charSequence = this.x;
        drstVar.f(charSequence != null && str.contentEquals(charSequence));
        emojiView.c(drstVar.a());
        emojiView.setOnClickListener(this.t);
        AtomicReference atomicReference = this.a;
        if (atomicReference.get() == null) {
            ((ekrd) ((ekrd) l.e()).h("com/google/android/libraries/inputmethod/emoji/picker/EmojiPickerPopupView", "setupEmojiView", 599, "EmojiPickerPopupView.java")).t("The first EmojiView is: %s", emojiView);
            atomicReference.set(emojiView);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void j(Context context, LinearLayout linearLayout, Drawable drawable, String str, ColorStateList colorStateList) throws Resources.NotFoundException {
        inflate(context, R.layout.emoji_picker_popup_image_view, linearLayout);
        ImageView imageView = (ImageView) linearLayout.getChildAt(1);
        g(imageView);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.emoji_popup_image_view_result_emoji_vertical_padding);
        imageView.setPadding(0, dimensionPixelSize, 0, dimensionPixelSize);
        imageView.setImageDrawable(drawable);
        imageView.setContentDescription(str);
        imageView.setImageTintList(colorStateList);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void k(View view, float f) {
        float paddingStart = view.getPaddingStart();
        float paddingTop = view.getPaddingTop();
        float f2 = paddingTop * f;
        view.setPaddingRelative((int) (paddingStart * f), (int) f2, (int) (view.getPaddingEnd() * f), (int) (view.getPaddingBottom() * f));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean l() {
        return this.h != -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean m() {
        return this.i != -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a() {
        return (this.e * this.v) + this.c.getPaddingStart() + this.c.getPaddingEnd() + this.b.getPaddingStart() + this.b.getPaddingEnd();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v6, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i, int i2, boolean z, LinearLayout linearLayout) {
        int i3;
        inflate(getContext(), R.layout.emoji_picker_popup_view, linearLayout);
        EmojiView emojiView = (EmojiView) linearLayout.getChildAt(i2);
        int i4 = i + i;
        if (z) {
            i3 = this.e;
        } else {
            i4++;
            i3 = this.e;
        }
        int i5 = (i4 * i3) + i2;
        if (i5 >= this.u.size()) {
            emojiView.setVisibility(4);
        } else {
            i(emojiView, (String) this.u.get(i5));
        }
        h(emojiView);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v8, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public final void c(LinearLayout linearLayout) throws Resources.NotFoundException {
        if (linearLayout == null) {
            return;
        }
        int childCount = linearLayout.getChildCount();
        if (childCount <= 0 || childCount > 2) {
            ((ekrd) ((ekrd) l.i()).h("com/google/android/libraries/inputmethod/emoji/picker/EmojiPickerPopupView", "processResultEmojiForRectangleLayout", 421, "EmojiPickerPopupView.java")).q("processResultEmojiForRectangleLayout(): unexpected emoji result row size");
        }
        if (childCount == 2) {
            linearLayout.removeViewAt(1);
        }
        Context context = getContext();
        if (l() && m()) {
            inflate(context, R.layout.emoji_picker_popup_view, linearLayout);
            EmojiView emojiView = (EmojiView) linearLayout.getChildAt(1);
            g(emojiView);
            i(emojiView, (String) this.u.get((this.h * this.e) + this.i + 1));
            return;
        }
        if (l()) {
            j(context, linearLayout, e(context, 0, this.h), f(context, 0, this.h), null);
        } else {
            if (m()) {
                j(context, linearLayout, e(context, 1, this.i), f(context, 1, this.i), null);
                return;
            }
            Drawable drawableE = e(context, 0, 0);
            int i = this.h;
            j(context, linearLayout, drawableE, f(context, i, i), ColorStateList.valueOf(-7829368));
        }
    }
}
