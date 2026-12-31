package com.sds.android.ttpod.component.emoticons;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import androidx.viewpager.widget.ViewPager;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;

import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.widget.SlidingClosableRelativeLayout;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class EmoticonsLayout extends RelativeLayout implements AdapterView.OnItemClickListener {

    /* renamed from: a */
    private Context context;

    /* renamed from: b */
    private Rect rect;

    /* renamed from: c */
    private int stateValue;

    /* renamed from: d */
    private ActionCallback actionCallback;

    /* renamed from: e */
    private ViewPager vpContains;

    /* renamed from: f */
    private ArrayList<View> viewList;

    /* renamed from: g */
    private LinearLayout imageAvatar;

    /* renamed from: h */
    private ArrayList<ImageView> imageViewList;

    /* renamed from: i */
    private List<List<ChatEmoji>> listChatEmojiList;

    /* renamed from: j */
    private View layoutEmoticons;

    /* renamed from: k */
    private EditText editText;

    /* renamed from: l */
    private List<EmoticonsAdapter> emoticonsAdapterList;

    /* renamed from: m */
    private int stateValue2;

    /* renamed from: com.sds.android.ttpod.component.emoticons.EmoticonsLayout$a */
    /* loaded from: classes.dex */
    public interface ActionCallback {
        /* renamed from: a */
        void handleChatEmoji(ChatEmoji chatEmoji);
    }

    public EmoticonsLayout(Context context) {
        super(context);
        this.stateValue = 0;
        this.stateValue2 = 0;
        this.context = context;
    }

    public void setmMaxLength(int i) {
        this.stateValue = i;
    }

    public EmoticonsLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.stateValue = 0;
        this.stateValue2 = 0;
        this.context = context;
    }

    /* renamed from: a */
    public void handleSlidingClosableRelativeLayout(final SlidingClosableRelativeLayout slidingClosableRelativeLayout) {
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.sds.android.ttpod.component.emoticons.EmoticonsLayout.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                EmoticonsLayout.this.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                int height = slidingClosableRelativeLayout.getHeight();
                int height2 = slidingClosableRelativeLayout.getHeight();
                EmoticonsLayout.this.rect = new Rect(0, height2 - DisplayUtils.dp2px((int) 190), height, height2);
            }
        });
    }

    public Rect getRectEmoticons() {
        return this.rect;
    }

    public EmoticonsLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.stateValue = 0;
        this.stateValue2 = 0;
        this.context = context;
    }

    public void setOnCorpusSelectedListener(ActionCallback interfaceC1201a) {
        this.actionCallback = interfaceC1201a;
    }

    public void setInputEditText(EditText editText) {
        this.editText = editText;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        EmoticonConversionUtil.getEmoticonConversionUtil().handleContext2(((Activity) this.context).getApplication());
        this.listChatEmojiList = EmoticonConversionUtil.getEmoticonConversionUtil().getListChatEmojiList();
        performAction4();
    }

    /* renamed from: a */
    private void performAction4() {
        bindViews();
        performAction3();
        performAction2();
        performAction();
    }

    /* renamed from: b */
    private void bindViews() {
        this.vpContains = (ViewPager) findViewById(R.id.vp_contains);
        this.imageAvatar = (LinearLayout) findViewById(R.id.image_avatar);
        this.layoutEmoticons = findViewById(R.id.layout_emoticons);
    }

    /* renamed from: c */
    private void performAction3() {
        this.viewList = new ArrayList<>();
        View view = new View(this.context);
        view.setBackgroundColor(0);
        this.viewList.add(view);
        this.emoticonsAdapterList = new ArrayList();
        for (int i = 0; i < this.listChatEmojiList.size(); i++) {
            GridView gridView = new GridView(this.context);
            EmoticonsAdapter emoticonsAdapter = new EmoticonsAdapter(this.context, this.listChatEmojiList.get(i));
            gridView.setAdapter((ListAdapter) emoticonsAdapter);
            this.emoticonsAdapterList.add(emoticonsAdapter);
            gridView.setOnItemClickListener(this);
            gridView.setNumColumns(7);
            gridView.setBackgroundColor(0);
            gridView.setHorizontalSpacing(1);
            gridView.setVerticalSpacing(DisplayUtils.dp2px(15));
            gridView.setStretchMode(GridView.STRETCH_COLUMN_WIDTH);
            gridView.setCacheColorHint(0);
            gridView.setPadding(5, 0, 5, 0);
            gridView.setSelector(R.drawable.xml_musiccircle_emoticons_item);
            gridView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
            gridView.setGravity(17);
            this.viewList.add(gridView);
        }
        View view2 = new View(this.context);
        view2.setBackgroundColor(0);
        this.viewList.add(view2);
    }

    /* renamed from: d */
    private void performAction2() {
        this.imageViewList = new ArrayList<>();
        for (int i = 0; i < this.viewList.size(); i++) {
            ImageView imageView = new ImageView(this.context);
            imageView.setBackgroundResource(R.drawable.img_musiccircle_emoticons_dot_normal);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(new ViewGroup.LayoutParams(-2, -2));
            layoutParams.leftMargin = 10;
            layoutParams.rightMargin = 10;
            layoutParams.width = 8;
            layoutParams.height = 8;
            this.imageAvatar.addView(imageView, layoutParams);
            if (i == 0 || i == this.viewList.size() - 1) {
                imageView.setVisibility(View.GONE);
            }
            if (i == 1) {
                imageView.setBackgroundResource(R.drawable.img_musiccircle_emoticons_dot_selected);
            }
            this.imageViewList.add(imageView);
        }
    }

    /* renamed from: e */
    private void performAction() {
        this.vpContains.setAdapter(new EmoticonsPagerAdapter(this.viewList));
        this.vpContains.setCurrentItem(1);
        this.stateValue2 = 0;
        this.vpContains.setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.sds.android.ttpod.component.emoticons.EmoticonsLayout.2
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                EmoticonsLayout.this.stateValue2 = i - 1;
                EmoticonsLayout.this.updateContent(i);
                if (i == EmoticonsLayout.this.imageViewList.size() - 1 || i == 0) {
                    if (i == 0) {
                        EmoticonsLayout.this.vpContains.setCurrentItem(i + 1);
                        ((ImageView) EmoticonsLayout.this.imageViewList.get(1)).setBackgroundResource(R.drawable.img_musiccircle_emoticons_dot_selected);
                        return;
                    }
                    EmoticonsLayout.this.vpContains.setCurrentItem(i - 1);
                    ((ImageView) EmoticonsLayout.this.imageViewList.get(i - 1)).setBackgroundResource(R.drawable.img_musiccircle_emoticons_dot_selected);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }
        });
    }

    /* renamed from: a */
    public void updateContent(int i) {
        int i2 = 1;
        while (true) {
            int i3 = i2;
            if (i3 < this.imageViewList.size()) {
                if (i == i3) {
                    this.imageViewList.get(i3).setBackgroundResource(R.drawable.img_musiccircle_emoticons_dot_selected);
                } else {
                    this.imageViewList.get(i3).setBackgroundResource(R.drawable.img_musiccircle_emoticons_dot_normal);
                }
                i2 = i3 + 1;
            } else {
                return;
            }
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        int selectionStart;
        ChatEmoji chatEmoji = (ChatEmoji) this.emoticonsAdapterList.get(this.stateValue2).getItem(i);
        String obj = this.editText.getText().toString();
        if (chatEmoji.getStateValue() == R.drawable.xml_musiccircle_emoticons_delete && (selectionStart = this.editText.getSelectionStart()) > 0) {
            if ("]".equals(obj.substring(selectionStart - 1, selectionStart))) {
                this.editText.getText().delete(obj.lastIndexOf("["), selectionStart);
                return;
            }
            this.editText.getText().delete(selectionStart - 1, selectionStart);
        }
        if (!TextUtils.isEmpty(chatEmoji.getTextValue())) {
            if (this.actionCallback != null) {
                this.actionCallback.handleChatEmoji(chatEmoji);
            }
            String str = obj + chatEmoji.getTextValue();
            if (this.stateValue <= 0 || computeValue(str) / 2.0f <= this.stateValue) {
                this.editText.append(EmoticonConversionUtil.getEmoticonConversionUtil().getSpannableString2(getContext(), chatEmoji.getStateValue(), chatEmoji.getTextValue()));
            }
        }
    }

    /* renamed from: a */
    public static int computeValue(String str) {
        if (str == null) {
            return 0;
        }
        try {
            return 0 + str.replaceAll("[^\\x00-\\xff]", "**").length();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}
