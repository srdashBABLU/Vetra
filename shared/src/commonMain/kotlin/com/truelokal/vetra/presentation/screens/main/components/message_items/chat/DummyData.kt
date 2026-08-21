package com.truelokal.vetra.presentation.screens.main.components.message_items.chat

data class ChatMessage(
    val id: Long,
    val message: String,
    val timestamp: String,
    val type: MessageType
)

val sampleConversation = mutableListOf(
    ChatMessage(
        id = 1,
        message = "Hey! How are you?",
        timestamp = "10:20 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 2,
        message = "I'm doing great! How about you?",
        timestamp = "10:21 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 3,
        message = "I'm good too!",
        timestamp = "10:21 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 4,
        message = "Are you free this evening?",
        timestamp = "10:22 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 5,
        message = "Yes, I should be free after 7.",
        timestamp = "10:23 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 6,
        message = "Perfect! Let's go out for dinner.",
        timestamp = "10:23 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 7,
        message = "Sounds good 😄",
        timestamp = "10:24 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 8,
        message = "I'll send you the location later.",
        timestamp = "10:24 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 9,
        message = "Okay 👍",
        timestamp = "10:25 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 10,
        message = "Actually its been a long time since my divorce, if you are comfortable could i meet with your kids !",
        timestamp = "10:25 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 11,
        message = "Okay 👍",
        timestamp = "10:25 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 12,
        message = "please, let me know when should we meet !",
        timestamp = "10:25 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 13,
        message = "Ofcourse the see you here this weekend.",
        timestamp = "10:25 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 14,
        message = "Hey i dont want to make this akward since i dont know what the kids like could you let me know what should i pick for them !",
        timestamp = "10:25 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 15,
        message = "Ahh its okay the kids dont like being judged that way so its best to come empty handed ! no worries i would handle them if anything goes wrong !",
        timestamp = "10:25 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 16,
        message = "Pardon me i have to go, as i need to cook for them.. see you then..",
        timestamp = "10:25 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 17,
        message = "No problem! Take your time.",
        timestamp = "10:33 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 18,
        message = "Actually, before you go, what time should I come on Saturday?",
        timestamp = "10:34 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 19,
        message = "Around 5 PM should be fine.",
        timestamp = "10:35 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 20,
        message = "Great. I'll be there around 5.",
        timestamp = "10:35 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 21,
        message = "Perfect 😊",
        timestamp = "10:36 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 22,
        message = "Do they usually like board games?",
        timestamp = "10:37 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 23,
        message = "Yes, especially the younger one. He can spend hours playing them.",
        timestamp = "10:38 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 24,
        message = "That's actually good to know. I haven't played a board game in years 😂",
        timestamp = "10:39 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 25,
        message = "Don't worry, you'll probably have more fun than they do.",
        timestamp = "10:40 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 26,
        message = "Haha, we'll see about that.",
        timestamp = "10:41 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 27,
        message = "What kind of food do they like?",
        timestamp = "10:42 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 28,
        message = "Pizza is usually a safe choice.",
        timestamp = "10:43 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 29,
        message = "Pizza it is 🍕",
        timestamp = "10:43 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 30,
        message = "Although the older one is trying to eat healthier these days.",
        timestamp = "10:44 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 31,
        message = "Then I'll make sure we have something healthy as well.",
        timestamp = "10:45 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 32,
        message = "You really don't have to do all that.",
        timestamp = "10:46 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 33,
        message = "I know, but I want everyone to feel comfortable.",
        timestamp = "10:47 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 34,
        message = "That's very thoughtful of you.",
        timestamp = "10:48 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 35,
        message = "I'm just a little nervous, honestly.",
        timestamp = "10:49 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 36,
        message = "There's really nothing to be nervous about.",
        timestamp = "10:50 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 37,
        message = "They might ask you a million questions though 😂",
        timestamp = "10:51 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 38,
        message = "Well, I better prepare myself then.",
        timestamp = "10:52 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 39,
        message = "What's the most embarrassing question they've ever asked someone?",
        timestamp = "10:53 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 40,
        message = "Let's just say you should be prepared for absolutely anything.",
        timestamp = "10:54 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 41,
        message = "That doesn't make me feel better 😅",
        timestamp = "10:55 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 42,
        message = "You'll be fine.",
        timestamp = "10:56 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 43,
        message = "Anyway, I should really let you get back to cooking.",
        timestamp = "10:57 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 44,
        message = "Yes please 😂 I'm already running late.",
        timestamp = "10:58 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 45,
        message = "Go cook! I'll talk to you later.",
        timestamp = "10:59 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 46,
        message = "Talk later ❤️",
        timestamp = "11:00 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 47,
        message = "Good luck with dinner!",
        timestamp = "11:01 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 48,
        message = "Thanks! I'll message you tonight.",
        timestamp = "11:02 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 49,
        message = "Sounds good.",
        timestamp = "11:03 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 50,
        message = "See you Saturday 😊",
        timestamp = "11:04 AM",
        type = MessageType.Received
    ),

    // More varied long messages

    ChatMessage(
        id = 51,
        message = "Actually, one more thing. If you don't mind, could you tell me a little about what they enjoy doing after school? I just want to have something to talk about when I meet them.",
        timestamp = "11:15 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 52,
        message = "The younger one loves football and drawing. The older one is completely obsessed with photography and spends most of her free time taking pictures.",
        timestamp = "11:17 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 53,
        message = "Photography? That's actually something I'm interested in too.",
        timestamp = "11:18 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 54,
        message = "Then you'll probably have plenty to talk about.",
        timestamp = "11:19 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 55,
        message = "That's a relief 😄",
        timestamp = "11:20 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 56,
        message = "Just be yourself. That's all that matters.",
        timestamp = "11:21 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 57,
        message = "I'll try my best.",
        timestamp = "11:22 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 58,
        message = "Okay, now I really have to go.",
        timestamp = "11:23 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 59,
        message = "Alright. Talk later!",
        timestamp = "11:24 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 60,
        message = "Bye 👋",
        timestamp = "11:25 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 61,
        message = "Hey, I know I said I would talk to you tonight, but I finally finished cooking and the kids are watching a movie now.",
        timestamp = "8:42 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 62,
        message = "Hey! No worries. How was dinner?",
        timestamp = "8:44 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 63,
        message = "It was actually really good. They ate everything, which honestly feels like a miracle 😂",
        timestamp = "8:45 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 64,
        message = "Haha, then you definitely did something right.",
        timestamp = "8:46 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 65,
        message = "Maybe. Or maybe they were just really hungry.",
        timestamp = "8:47 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 66,
        message = "Either way, I'll take that as a good sign.",
        timestamp = "8:48 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 67,
        message = "So, are you still nervous about Saturday?",
        timestamp = "8:49 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 68,
        message = "A little. I haven't met someone's kids in a really long time, and I don't want to accidentally say something stupid.",
        timestamp = "8:50 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 69,
        message = "You probably will 😂",
        timestamp = "8:51 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 70,
        message = "Wow, thanks for the encouragement.",
        timestamp = "8:52 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 71,
        message = "I'm kidding! They'll probably like you.",
        timestamp = "8:53 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 72,
        message = "What if they don't?",
        timestamp = "8:54 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 73,
        message = "Then don't force anything. Just be friendly and let them decide how comfortable they want to be.",
        timestamp = "8:55 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 74,
        message = "That actually makes sense.",
        timestamp = "8:56 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 75,
        message = "Kids can usually tell when someone is trying too hard anyway.",
        timestamp = "8:57 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 76,
        message = "Okay, so no terrible jokes, no awkward gifts, and don't try too hard. Got it.",
        timestamp = "8:58 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 77,
        message = "Exactly 😄",
        timestamp = "8:59 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 78,
        message = "What about clothes? Is there anything I should avoid wearing?",
        timestamp = "9:00 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 79,
        message = "Just wear something comfortable. We're not going anywhere fancy.",
        timestamp = "9:01 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 80,
        message = "Good, because I was seriously considering wearing a suit.",
        timestamp = "9:02 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 81,
        message = "Please don't 😂",
        timestamp = "9:03 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 82,
        message = "Fine. The suit stays in the closet.",
        timestamp = "9:04 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 83,
        message = "Thank you.",
        timestamp = "9:05 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 84,
        message = "By the way, what movie are they watching?",
        timestamp = "9:06 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 85,
        message = "Some animated movie they've already watched about ten times.",
        timestamp = "9:07 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 86,
        message = "Kids really can watch the same movie endlessly.",
        timestamp = "9:08 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 87,
        message = "You have no idea. I can practically recite the entire thing now.",
        timestamp = "9:09 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 88,
        message = "Maybe I'll get tested on it Saturday.",
        timestamp = "9:10 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 89,
        message = "Honestly, they might ask you what your favorite character is.",
        timestamp = "9:11 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 90,
        message = "And what happens if I choose the wrong one?",
        timestamp = "9:12 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 91,
        message = "Then I guess your chances of surviving Saturday are pretty low.",
        timestamp = "9:13 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 92,
        message = "This meeting is becoming more terrifying by the minute.",
        timestamp = "9:14 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 93,
        message = "You're overthinking it.",
        timestamp = "9:15 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 94,
        message = "Probably.",
        timestamp = "9:16 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 95,
        message = "Just come over, have dinner with us, talk to them, and see how things go.",
        timestamp = "9:17 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 96,
        message = "That sounds much easier when you say it like that.",
        timestamp = "9:18 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 97,
        message = "Because it is.",
        timestamp = "9:19 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 98,
        message = "Okay. Saturday at 5 PM.",
        timestamp = "9:20 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 99,
        message = "Saturday at 5 PM.",
        timestamp = "9:21 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 100,
        message = "I'll be there.",
        timestamp = "9:22 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 101,
        message = "Good 😊",
        timestamp = "9:23 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 102,
        message = "You know, I actually feel a lot less nervous now.",
        timestamp = "9:24 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 103,
        message = "I'm glad.",
        timestamp = "9:25 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 104,
        message = "Thanks for talking me through all of this.",
        timestamp = "9:26 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 105,
        message = "Anytime.",
        timestamp = "9:27 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 106,
        message = "I should probably let you get some rest.",
        timestamp = "9:28 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 107,
        message = "Yeah, tomorrow is going to be busy.",
        timestamp = "9:29 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 108,
        message = "Good night then.",
        timestamp = "9:30 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 109,
        message = "Good night. Sleep well ❤️",
        timestamp = "9:31 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 110,
        message = "You too.",
        timestamp = "9:32 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 111,
        message = "See you tomorrow.",
        timestamp = "9:33 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 112,
        message = "See you ❤️",
        timestamp = "9:34 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 113,
        message = "Actually, I forgot to ask you something.",
        timestamp = "9:48 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 114,
        message = "What's up?",
        timestamp = "9:49 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 115,
        message = "Do you have any food allergies? I want to make sure I don't accidentally cook something you can't eat.",
        timestamp = "9:50 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 116,
        message = "No allergies that I know of. I'm pretty easy when it comes to food.",
        timestamp = "9:51 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 117,
        message = "Good. That makes my life easier.",
        timestamp = "9:52 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 118,
        message = "I can also bring dessert if you'd like.",
        timestamp = "9:53 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 119,
        message = "You don't have to bring anything!",
        timestamp = "9:54 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 120,
        message = "I know, but I want to.",
        timestamp = "9:55 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 121,
        message = "Okay, now you really need to go to sleep 😂",
        timestamp = "9:56 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 122,
        message = "I know, I know. I'm going now.",
        timestamp = "9:57 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 123,
        message = "Good.",
        timestamp = "9:58 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 124,
        message = "Wait.",
        timestamp = "9:59 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 125,
        message = "What now? 😄",
        timestamp = "10:00 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 126,
        message = "I just realized Saturday is actually tomorrow.",
        timestamp = "10:01 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 127,
        message = "Yes... that's generally how Saturdays work.",
        timestamp = "10:02 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 128,
        message = "Okay, don't make fun of me.",
        timestamp = "10:03 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 129,
        message = "I'm trying very hard not to.",
        timestamp = "10:04 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 130,
        message = "I think I'm nervous because this actually matters to me.",
        timestamp = "10:05 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 131,
        message = "I know. And that's exactly why you shouldn't try to make everything perfect.",
        timestamp = "10:06 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 132,
        message = "Just be yourself, talk to them normally, and let the evening happen naturally.",
        timestamp = "10:07 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 133,
        message = "I'll remember that.",
        timestamp = "10:08 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 134,
        message = "And if you get nervous, just ask them about football or photography.",
        timestamp = "10:09 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 135,
        message = "Right. Football for him, photography for her.",
        timestamp = "10:10 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 136,
        message = "Exactly.",
        timestamp = "10:11 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 137,
        message = "I think I can handle that.",
        timestamp = "10:12 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 138,
        message = "You definitely can.",
        timestamp = "10:13 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 139,
        message = "Okay, good night for real this time.",
        timestamp = "10:14 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 140,
        message = "Good night 😂",
        timestamp = "10:15 PM",
        type = MessageType.Received
    ),

    ChatMessage(
        id = 141,
        message = "Good morning.",
        timestamp = "8:12 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 142,
        message = "Morning! I actually slept surprisingly well.",
        timestamp = "8:15 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 143,
        message = "That's good. Are you still coming at 5?",
        timestamp = "8:16 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 144,
        message = "Absolutely.",
        timestamp = "8:17 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 145,
        message = "Perfect. I'll start preparing everything after lunch.",
        timestamp = "8:18 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 146,
        message = "Do you need any help with anything?",
        timestamp = "8:19 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 147,
        message = "No, I've got it covered.",
        timestamp = "8:20 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 148,
        message = "Okay. I'll bring dessert anyway.",
        timestamp = "8:21 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 149,
        message = "You really are determined about that dessert 😂",
        timestamp = "8:22 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 150,
        message = "Very determined.",
        timestamp = "8:23 AM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 151,
        message = "What kind?",
        timestamp = "8:24 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 152,
        message = "I was thinking chocolate cake.",
        timestamp = "8:25 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 153,
        message = "That's probably going to disappear very quickly.",
        timestamp = "8:26 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 154,
        message = "Then I'll consider that a successful dessert.",
        timestamp = "8:27 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 155,
        message = "Fair enough.",
        timestamp = "8:28 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 156,
        message = "What time do you normally have dinner?",
        timestamp = "8:29 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 157,
        message = "Usually around 7, but we'll probably eat a little earlier tomorrow.",
        timestamp = "8:30 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 158,
        message = "That works perfectly.",
        timestamp = "8:31 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 159,
        message = "I'll message you when I'm leaving.",
        timestamp = "8:32 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 160,
        message = "Okay. Drive safely.",
        timestamp = "8:33 AM",
        type = MessageType.Received
    ),

    ChatMessage(
        id = 161,
        message = "I'm leaving now.",
        timestamp = "4:22 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 162,
        message = "Already? I thought you'd leave around 4:30.",
        timestamp = "4:23 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 163,
        message = "I figured I'd rather arrive a little early than make everyone wait.",
        timestamp = "4:24 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 164,
        message = "That's fine. Just don't rush.",
        timestamp = "4:25 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 165,
        message = "I won't.",
        timestamp = "4:26 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 166,
        message = "We're almost ready here.",
        timestamp = "4:27 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 167,
        message = "Perfect.",
        timestamp = "4:28 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 168,
        message = "The kids are already asking when you're coming.",
        timestamp = "4:29 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 169,
        message = "Oh no 😂",
        timestamp = "4:30 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 170,
        message = "I told you they would be curious.",
        timestamp = "4:31 PM",
        type = MessageType.Received
    ),

    ChatMessage(
        id = 171,
        message = "What did you tell them about me?",
        timestamp = "4:32 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 172,
        message = "Only good things.",
        timestamp = "4:33 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 173,
        message = "That's a lot of pressure.",
        timestamp = "4:34 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 174,
        message = "You'll be okay.",
        timestamp = "4:35 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 175,
        message = "Five minutes away.",
        timestamp = "4:48 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 176,
        message = "Okay, see you soon.",
        timestamp = "4:49 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 177,
        message = "I'm here.",
        timestamp = "5:01 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 178,
        message = "Come in.",
        timestamp = "5:01 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 179,
        message = "Wish me luck.",
        timestamp = "5:02 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 180,
        message = "You don't need luck. Just be yourself ❤️",
        timestamp = "5:02 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 181,
        message = "Everything went better than I expected.",
        timestamp = "7:42 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 182,
        message = "I told you it would.",
        timestamp = "7:43 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 183,
        message = "The kids were actually really nice.",
        timestamp = "7:44 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 184,
        message = "They liked you too.",
        timestamp = "7:45 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 185,
        message = "Really?",
        timestamp = "7:46 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 186,
        message = "Yes. The younger one asked if you were coming back again.",
        timestamp = "7:47 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 187,
        message = "That's honestly the best thing you could have told me.",
        timestamp = "7:48 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 188,
        message = "And apparently your chocolate cake was a huge success.",
        timestamp = "7:49 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 189,
        message = "I knew the cake would save me.",
        timestamp = "7:50 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 190,
        message = "Definitely 😂",
        timestamp = "7:51 PM",
        type = MessageType.Received
    ),

    ChatMessage(
        id = 191,
        message = "They spent almost twenty minutes showing me their drawings.",
        timestamp = "7:52 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 192,
        message = "The drawings were actually pretty impressive.",
        timestamp = "7:53 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 193,
        message = "I could tell how proud they were when they showed them to me.",
        timestamp = "7:54 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 194,
        message = "That means a lot. They don't usually open up to people immediately.",
        timestamp = "7:55 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 195,
        message = "I'm glad they felt comfortable.",
        timestamp = "7:56 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 196,
        message = "You handled everything really naturally.",
        timestamp = "7:57 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 197,
        message = "I was definitely nervous at first.",
        timestamp = "7:58 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 198,
        message = "I could tell 😄",
        timestamp = "7:59 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 199,
        message = "You could tell?",
        timestamp = "8:00 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 200,
        message = "You kept adjusting your sleeves every five minutes.",
        timestamp = "8:01 PM",
        type = MessageType.Received
    ),

    ChatMessage(
        id = 201,
        message = "Okay, I didn't realize I was doing that.",
        timestamp = "8:02 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 202,
        message = "It was cute.",
        timestamp = "8:03 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 203,
        message = "Cute? I'll take that.",
        timestamp = "8:04 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 204,
        message = "You should.",
        timestamp = "8:05 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 205,
        message = "So what are the kids doing now?",
        timestamp = "8:06 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 206,
        message = "They're upstairs getting ready for bed.",
        timestamp = "8:07 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 207,
        message = "And you're finally getting a moment to relax.",
        timestamp = "8:08 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 208,
        message = "Exactly. I finally have five minutes of peace.",
        timestamp = "8:09 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 209,
        message = "Enjoy those five minutes.",
        timestamp = "8:10 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 210,
        message = "I definitely will.",
        timestamp = "8:11 PM",
        type = MessageType.Received
    ),

    ChatMessage(
        id = 211,
        message = "By the way, I wanted to thank you for trusting me enough to let me meet them.",
        timestamp = "8:12 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 212,
        message = "You don't have to thank me.",
        timestamp = "8:13 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 213,
        message = "I do. I know that's not something you take lightly.",
        timestamp = "8:14 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 214,
        message = "You're right, I don't. But tonight made me feel like I made the right decision.",
        timestamp = "8:15 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 215,
        message = "I'm really happy to hear that.",
        timestamp = "8:16 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 216,
        message = "Me too.",
        timestamp = "8:17 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 217,
        message = "Do you think we should do something together again next weekend?",
        timestamp = "8:18 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 218,
        message = "I think that would be nice.",
        timestamp = "8:19 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 219,
        message = "Maybe somewhere outside this time?",
        timestamp = "8:20 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 220,
        message = "That sounds good. The kids love going to the park.",
        timestamp = "8:21 PM",
        type = MessageType.Received
    ),

    ChatMessage(
        id = 221,
        message = "A park sounds perfect.",
        timestamp = "8:22 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 222,
        message = "There's a really nice one about twenty minutes from here.",
        timestamp = "8:23 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 223,
        message = "I've never been there.",
        timestamp = "8:24 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 224,
        message = "Then we'll show it to you.",
        timestamp = "8:25 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 225,
        message = "Deal.",
        timestamp = "8:26 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 226,
        message = "I'll bring the camera next time.",
        timestamp = "8:27 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 227,
        message = "The older one will love that.",
        timestamp = "8:28 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 228,
        message = "Maybe she can teach me something about photography.",
        timestamp = "8:29 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 229,
        message = "She'll probably correct everything you do 😂",
        timestamp = "8:30 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 230,
        message = "Then I'll pretend I know nothing and let her teach me.",
        timestamp = "8:31 PM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 231,
        message = "That's probably the smartest strategy.",
        timestamp = "8:32 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 232,
        message = "I'm learning quickly.",
        timestamp = "8:33 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 233,
        message = "Apparently.",
        timestamp = "8:34 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 234,
        message = "How are you feeling about everything now?",
        timestamp = "8:35 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 235,
        message = "Honestly? Much better than I expected.",
        timestamp = "8:36 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 236,
        message = "I'm glad.",
        timestamp = "8:37 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 237,
        message = "Tonight was important for me too.",
        timestamp = "8:38 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 238,
        message = "I'm happy I could be part of it.",
        timestamp = "8:39 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 239,
        message = "You were more than just part of it.",
        timestamp = "8:40 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 240,
        message = "Thank you.",
        timestamp = "8:41 PM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 241,
        message = "Anyway, I should probably get the kids to bed before they find another movie to watch.",
        timestamp = "8:42 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 242,
        message = "Good luck with that.",
        timestamp = "8:43 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 243,
        message = "I'll need it.",
        timestamp = "8:44 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 244,
        message = "Talk tomorrow?",
        timestamp = "8:45 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 245,
        message = "Definitely.",
        timestamp = "8:46 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 246,
        message = "Good night.",
        timestamp = "8:47 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 247,
        message = "Good night ❤️",
        timestamp = "8:48 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 248,
        message = "Sleep well.",
        timestamp = "8:49 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 249,
        message = "You too.",
        timestamp = "8:50 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 250,
        message = "See you tomorrow.",
        timestamp = "8:51 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 251,
        message = "Good morning 😊",
        timestamp = "8:05 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 252,
        message = "Morning! Did everyone sleep well?",
        timestamp = "8:07 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 253,
        message = "Mostly. The younger one woke up ridiculously early.",
        timestamp = "8:08 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 254,
        message = "How early?",
        timestamp = "8:09 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 255,
        message = "Five thirty.",
        timestamp = "8:10 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 256,
        message = "That's not early. That's basically the middle of the night.",
        timestamp = "8:11 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 257,
        message = "Exactly what I told him.",
        timestamp = "8:12 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 258,
        message = "And what was apparently so important that he had to wake everyone up?",
        timestamp = "8:13 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 259,
        message = "He wanted to show me a drawing he finished before going to bed.",
        timestamp = "8:14 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 260,
        message = "Okay, that's actually pretty adorable.",
        timestamp = "8:15 AM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 261,
        message = "It was. He was so proud of it.",
        timestamp = "8:16 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 262,
        message = "Did he show it to you yesterday?",
        timestamp = "8:17 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 263,
        message = "No, apparently he decided it wasn't finished yet.",
        timestamp = "8:18 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 264,
        message = "Sounds like he takes his art seriously.",
        timestamp = "8:19 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 265,
        message = "He definitely does.",
        timestamp = "8:20 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 266,
        message = "What are you doing today?",
        timestamp = "8:21 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 267,
        message = "Nothing too exciting. Some work in the morning and probably a quiet afternoon.",
        timestamp = "8:22 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 268,
        message = "Sounds peaceful.",
        timestamp = "8:23 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 269,
        message = "It probably won't stay peaceful for very long.",
        timestamp = "8:24 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 270,
        message = "Kids have a way of changing that.",
        timestamp = "8:25 AM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 271,
        message = "Exactly.",
        timestamp = "8:26 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 272,
        message = "Are you working today?",
        timestamp = "8:27 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 273,
        message = "A little. I have a few things to finish before lunch.",
        timestamp = "8:28 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 274,
        message = "Don't let me distract you then.",
        timestamp = "8:29 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 275,
        message = "You're not distracting me.",
        timestamp = "8:30 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 276,
        message = "That's good to know.",
        timestamp = "8:31 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 277,
        message = "I'll probably finish everything by noon.",
        timestamp = "8:32 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 278,
        message = "Then maybe we can talk later.",
        timestamp = "8:33 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 279,
        message = "I'd like that.",
        timestamp = "8:34 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 280,
        message = "Good 😊",
        timestamp = "8:35 AM",
        type = MessageType.Received
    ),

    ChatMessage(
        id = 281,
        message = "I just realized I never asked what your favorite kind of music is.",
        timestamp = "12:18 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 282,
        message = "That's a difficult question.",
        timestamp = "12:19 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 283,
        message = "Why?",
        timestamp = "12:20 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 284,
        message = "Because it depends on my mood. Sometimes I want something quiet, sometimes something energetic, and sometimes I just want to listen to old songs.",
        timestamp = "12:21 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 285,
        message = "That's actually a pretty good answer.",
        timestamp = "12:22 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 286,
        message = "What about you?",
        timestamp = "12:23 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 287,
        message = "Pretty much the same. Although I have one playlist that I listen to way too often.",
        timestamp = "12:24 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 288,
        message = "How often is way too often?",
        timestamp = "12:25 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 289,
        message = "Probably enough that I know the order of every song without looking.",
        timestamp = "12:26 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 290,
        message = "Okay, that's definitely too often 😂",
        timestamp = "12:27 PM",
        type = MessageType.Received
    ),

    ChatMessage(
        id = 291,
        message = "I'll accept that judgment.",
        timestamp = "12:28 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 292,
        message = "Send me the playlist sometime.",
        timestamp = "12:29 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 293,
        message = "Sure, but I reserve the right to be embarrassed by some of the songs.",
        timestamp = "12:30 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 294,
        message = "No judgment here.",
        timestamp = "12:31 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 295,
        message = "That's exactly what someone says before judging.",
        timestamp = "12:32 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 296,
        message = "Maybe a little.",
        timestamp = "12:33 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 297,
        message = "I knew it.",
        timestamp = "12:34 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 298,
        message = "Anyway, I'm going to make lunch.",
        timestamp = "12:35 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 299,
        message = "What are you making?",
        timestamp = "12:36 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 300,
        message = "Something very simple because I'm not cooking another complicated meal today.",
        timestamp = "12:37 PM",
        type = MessageType.Received
    ),

    ChatMessage(
        id = 301,
        message = "Fair enough.",
        timestamp = "12:38 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 302,
        message = "I'll talk to you later.",
        timestamp = "12:39 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 303,
        message = "Okay, enjoy lunch.",
        timestamp = "12:40 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 304,
        message = "Thanks.",
        timestamp = "12:41 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 305,
        message = "I'm back.",
        timestamp = "2:18 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 306,
        message = "That was fast.",
        timestamp = "2:19 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 307,
        message = "Lunch was faster than expected.",
        timestamp = "2:20 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 308,
        message = "So what are you doing now?",
        timestamp = "2:21 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 309,
        message = "I'm sitting here trying to decide whether I should go for a walk or just stay home.",
        timestamp = "2:22 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 310,
        message = "Go for the walk.",
        timestamp = "2:23 PM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 311,
        message = "You sound very confident about that.",
        timestamp = "2:24 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 312,
        message = "Because you'll probably feel better afterward.",
        timestamp = "2:25 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 313,
        message = "You're probably right.",
        timestamp = "2:26 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 314,
        message = "Send me a picture when you're outside.",
        timestamp = "2:27 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 315,
        message = "Only if you promise not to judge my photography skills.",
        timestamp = "2:28 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 316,
        message = "Deal.",
        timestamp = "2:29 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 317,
        message = "Okay, I'm going.",
        timestamp = "2:30 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 318,
        message = "Have fun.",
        timestamp = "2:31 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 319,
        message = "I will.",
        timestamp = "2:32 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 320,
        message = "Talk soon.",
        timestamp = "2:33 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 321,
        message = "I'm back from the walk.",
        timestamp = "3:18 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 322,
        message = "Did you take any pictures?",
        timestamp = "3:19 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 323,
        message = "I did. I actually found a really nice little trail that I didn't know was there.",
        timestamp = "3:20 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 324,
        message = "See? I told you going outside was a good idea.",
        timestamp = "3:21 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 325,
        message = "Fine, you were right.",
        timestamp = "3:22 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 326,
        message = "I'm going to remember this moment.",
        timestamp = "3:23 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 327,
        message = "Don't get used to it.",
        timestamp = "3:24 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 328,
        message = "Too late.",
        timestamp = "3:25 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 329,
        message = "Anyway, the trail was beautiful. There were trees everywhere and the weather was perfect.",
        timestamp = "3:26 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 330,
        message = "That sounds like somewhere I'd enjoy.",
        timestamp = "3:27 PM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 331,
        message = "You probably would.",
        timestamp = "3:28 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 332,
        message = "Maybe we should go there together sometime.",
        timestamp = "3:29 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 333,
        message = "I'd like that.",
        timestamp = "3:30 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 334,
        message = "Then it's a plan.",
        timestamp = "3:31 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 335,
        message = "A plan that involves walking?",
        timestamp = "3:32 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 336,
        message = "Yes.",
        timestamp = "3:33 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 337,
        message = "I'm not sure I agreed to that part.",
        timestamp = "3:34 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 338,
        message = "You can survive one walk.",
        timestamp = "3:35 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 339,
        message = "We'll see.",
        timestamp = "3:36 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 340,
        message = "What are you doing tonight?",
        timestamp = "3:37 PM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 341,
        message = "Probably staying home. The kids want to watch another movie.",
        timestamp = "3:38 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 342,
        message = "Another one?",
        timestamp = "3:39 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 343,
        message = "Apparently they have an endless supply.",
        timestamp = "3:40 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 344,
        message = "Maybe I should send you a list of movies to watch.",
        timestamp = "3:41 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 345,
        message = "Please don't. I'll never finish my own list.",
        timestamp = "3:42 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 346,
        message = "Fair enough 😂",
        timestamp = "3:43 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 347,
        message = "Do you have any plans for tomorrow?",
        timestamp = "3:44 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 348,
        message = "Nothing fixed yet.",
        timestamp = "3:45 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 349,
        message = "Maybe we could meet for coffee.",
        timestamp = "3:46 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 350,
        message = "I'd like that.",
        timestamp = "3:47 PM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 351,
        message = "Morning or afternoon?",
        timestamp = "3:48 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 352,
        message = "Afternoon works better for me.",
        timestamp = "3:49 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 353,
        message = "Around 3?",
        timestamp = "3:50 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 354,
        message = "Perfect.",
        timestamp = "3:51 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 355,
        message = "I'll send you the location tomorrow.",
        timestamp = "3:52 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 356,
        message = "Sounds good.",
        timestamp = "3:53 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 357,
        message = "I think the kids are calling me.",
        timestamp = "3:54 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 358,
        message = "Go see what they need.",
        timestamp = "3:55 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 359,
        message = "Probably something completely unnecessary.",
        timestamp = "3:56 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 360,
        message = "That's usually how it works.",
        timestamp = "3:57 PM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 361,
        message = "I'm back.",
        timestamp = "4:21 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 362,
        message = "What happened?",
        timestamp = "4:22 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 363,
        message = "They wanted to show me something they built.",
        timestamp = "4:23 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 364,
        message = "Was it actually impressive?",
        timestamp = "4:24 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 365,
        message = "Surprisingly, yes.",
        timestamp = "4:25 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 366,
        message = "What did they build?",
        timestamp = "4:26 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 367,
        message = "A little model city out of cardboard, paper, and some old boxes.",
        timestamp = "4:27 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 368,
        message = "That actually sounds really cool.",
        timestamp = "4:28 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 369,
        message = "They even made tiny roads and little buildings.",
        timestamp = "4:29 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 370,
        message = "Okay, I definitely want to see that.",
        timestamp = "4:30 PM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 371,
        message = "I'll send you a picture.",
        timestamp = "4:31 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 372,
        message = "That's adorable.",
        timestamp = "4:32 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 373,
        message = "They spent almost the entire afternoon working on it.",
        timestamp = "4:33 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 374,
        message = "I can imagine how proud they must be.",
        timestamp = "4:34 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 375,
        message = "They were arguing about where to put the park.",
        timestamp = "4:35 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 376,
        message = "Of course they were.",
        timestamp = "4:36 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 377,
        message = "Apparently the park was supposed to be in the middle of the city.",
        timestamp = "4:37 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 378,
        message = "And someone disagreed?",
        timestamp = "4:38 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 379,
        message = "Very strongly.",
        timestamp = "4:39 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 380,
        message = "Sounds like a serious architectural debate.",
        timestamp = "4:40 PM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 381,
        message = "It really was.",
        timestamp = "4:41 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 382,
        message = "Who won?",
        timestamp = "4:42 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 383,
        message = "They eventually compromised.",
        timestamp = "4:43 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 384,
        message = "Good. Important lesson.",
        timestamp = "4:44 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 385,
        message = "Exactly.",
        timestamp = "4:45 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 386,
        message = "Do you want to see the picture now?",
        timestamp = "4:46 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 387,
        message = "Absolutely.",
        timestamp = "4:47 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 388,
        message = "Sending it now.",
        timestamp = "4:48 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 389,
        message = "Wow, they actually did a really good job.",
        timestamp = "4:49 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 390,
        message = "I told you.",
        timestamp = "4:50 PM",
        type = MessageType.Received
    ),

    ChatMessage(
        id = 391,
        message = "I think they're going to be really excited to show it to me next time.",
        timestamp = "4:51 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 392,
        message = "They definitely will.",
        timestamp = "4:52 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 393,
        message = "Okay, now I'm looking forward to next weekend.",
        timestamp = "4:53 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 394,
        message = "Me too.",
        timestamp = "4:54 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 395,
        message = "I have a feeling this is going to become a regular thing.",
        timestamp = "4:55 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 396,
        message = "I wouldn't mind that.",
        timestamp = "4:56 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 397,
        message = "Neither would I.",
        timestamp = "4:57 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 398,
        message = "Then I guess we'll see where this goes.",
        timestamp = "4:58 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 399,
        message = "I think I'd like to find out.",
        timestamp = "4:59 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 400,
        message = "Me too ❤️",
        timestamp = "5:00 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 401,
        message = "Good morning.",
        timestamp = "8:10 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 402,
        message = "Morning! Did you sleep well?",
        timestamp = "8:11 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 403,
        message = "Better than expected.",
        timestamp = "8:12 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 404,
        message = "That's good.",
        timestamp = "8:13 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 405,
        message = "I was thinking about yesterday.",
        timestamp = "8:14 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 406,
        message = "About what?",
        timestamp = "8:15 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 407,
        message = "How quickly everything started feeling normal.",
        timestamp = "8:16 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 408,
        message = "I felt that too.",
        timestamp = "8:17 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 409,
        message = "I was expecting everything to feel awkward.",
        timestamp = "8:18 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 410,
        message = "It probably helped that you didn't try to force anything.",
        timestamp = "8:19 AM",
        type = MessageType.Received
    ),

    ChatMessage(
        id = 411,
        message = "I think I finally learned that lesson.",
        timestamp = "8:20 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 412,
        message = "Finally? 😂",
        timestamp = "8:21 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 413,
        message = "Hey, some lessons take time.",
        timestamp = "8:22 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 414,
        message = "Apparently.",
        timestamp = "8:23 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 415,
        message = "What are you doing this morning?",
        timestamp = "8:24 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 416,
        message = "Getting the kids ready and then heading out for a few errands.",
        timestamp = "8:25 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 417,
        message = "Busy morning then.",
        timestamp = "8:26 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 418,
        message = "Very.",
        timestamp = "8:27 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 419,
        message = "Need any help?",
        timestamp = "8:28 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 420,
        message = "No, but thank you.",
        timestamp = "8:29 AM",
        type = MessageType.Received
    ),

    ChatMessage(
        id = 421,
        message = "Okay. I'll let you get started.",
        timestamp = "8:30 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 422,
        message = "Talk later.",
        timestamp = "8:31 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 423,
        message = "Talk later.",
        timestamp = "8:32 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 424,
        message = "Wait, I just remembered something.",
        timestamp = "9:05 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 425,
        message = "What did you remember?",
        timestamp = "9:06 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 426,
        message = "The park we talked about yesterday has a small café nearby.",
        timestamp = "9:07 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 427,
        message = "That's convenient.",
        timestamp = "9:08 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 428,
        message = "It is. We could grab something afterward.",
        timestamp = "9:09 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 429,
        message = "Sounds like a plan.",
        timestamp = "9:10 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 430,
        message = "I'll make sure the kids are okay with it.",
        timestamp = "9:11 AM",
        type = MessageType.Received
    ),

    ChatMessage(
        id = 431,
        message = "Of course.",
        timestamp = "9:12 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 432,
        message = "They're usually pretty easygoing.",
        timestamp = "9:13 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 433,
        message = "I've noticed.",
        timestamp = "9:14 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 434,
        message = "Although the younger one has very strong opinions about ice cream.",
        timestamp = "9:15 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 435,
        message = "Very strong opinions?",
        timestamp = "9:16 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 436,
        message = "Apparently chocolate is the only acceptable flavor.",
        timestamp = "9:17 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 437,
        message = "Honestly, I respect that.",
        timestamp = "9:18 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 438,
        message = "I knew you'd say that.",
        timestamp = "9:19 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 439,
        message = "We're already getting along.",
        timestamp = "9:20 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 440,
        message = "Exactly 😂",
        timestamp = "9:21 AM",
        type = MessageType.Received
    ),

    ChatMessage(
        id = 441,
        message = "I'm starting to think this weekend might be fun.",
        timestamp = "11:32 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 442,
        message = "I think it will be.",
        timestamp = "11:33 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 443,
        message = "Did you finish your errands?",
        timestamp = "11:34 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 444,
        message = "Almost. I just have one more place to stop.",
        timestamp = "11:35 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 445,
        message = "Then you can finally relax.",
        timestamp = "11:36 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 446,
        message = "That's the plan.",
        timestamp = "11:37 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 447,
        message = "What are you doing?",
        timestamp = "11:38 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 448,
        message = "Trying to finish some work.",
        timestamp = "11:39 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 449,
        message = "Trying?",
        timestamp = "11:40 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 450,
        message = "I'm being distracted.",
        timestamp = "11:41 AM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 451,
        message = "By me?",
        timestamp = "11:42 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 452,
        message = "Maybe.",
        timestamp = "11:43 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 453,
        message = "I'll stop messaging you then.",
        timestamp = "11:44 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 454,
        message = "I didn't say you had to stop.",
        timestamp = "11:45 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 455,
        message = "I knew it.",
        timestamp = "11:46 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 456,
        message = "You're impossible.",
        timestamp = "11:47 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 457,
        message = "And yet you're still talking to me.",
        timestamp = "11:48 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 458,
        message = "Fair point.",
        timestamp = "11:49 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 459,
        message = "I'll take that as a compliment.",
        timestamp = "11:50 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 460,
        message = "You should.",
        timestamp = "11:51 AM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 461,
        message = "Okay, serious question.",
        timestamp = "1:15 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 462,
        message = "Go ahead.",
        timestamp = "1:16 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 463,
        message = "Where do you see yourself a year from now?",
        timestamp = "1:17 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 464,
        message = "That's a surprisingly difficult question.",
        timestamp = "1:18 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 465,
        message = "You don't have to have the perfect answer.",
        timestamp = "1:19 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 466,
        message = "I know. I just haven't really thought about it recently.",
        timestamp = "1:20 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 467,
        message = "Sometimes that's okay.",
        timestamp = "1:21 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 468,
        message = "Maybe I'd like to travel more.",
        timestamp = "1:22 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 469,
        message = "Where would you go?",
        timestamp = "1:23 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 470,
        message = "Somewhere I've never been before. Maybe somewhere quiet, with mountains and very little noise.",
        timestamp = "1:24 PM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 471,
        message = "That sounds nice.",
        timestamp = "1:25 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 472,
        message = "What about you?",
        timestamp = "1:26 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 473,
        message = "I'd like to see the ocean again.",
        timestamp = "1:27 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 474,
        message = "Again?",
        timestamp = "1:28 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 475,
        message = "It's been years since I've actually had time to enjoy it.",
        timestamp = "1:29 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 476,
        message = "Then maybe that's something we should change.",
        timestamp = "1:30 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 477,
        message = "Maybe we should.",
        timestamp = "1:31 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 478,
        message = "No pressure. Just an idea.",
        timestamp = "1:32 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 479,
        message = "I like the idea.",
        timestamp = "1:33 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 480,
        message = "Then we'll keep it on the list.",
        timestamp = "1:34 PM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 481,
        message = "Our list is getting surprisingly long.",
        timestamp = "3:02 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 482,
        message = "That's not necessarily a bad thing.",
        timestamp = "3:03 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 483,
        message = "True.",
        timestamp = "3:04 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 484,
        message = "We should actually write it down somewhere.",
        timestamp = "3:05 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 485,
        message = "I'll make a list.",
        timestamp = "3:06 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 486,
        message = "Make sure you include the park.",
        timestamp = "3:07 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 487,
        message = "And the ocean.",
        timestamp = "3:08 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 488,
        message = "And coffee.",
        timestamp = "3:09 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 489,
        message = "And dessert.",
        timestamp = "3:10 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 490,
        message = "Definitely dessert.",
        timestamp = "3:11 PM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 491,
        message = "I think we're missing something.",
        timestamp = "3:12 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 492,
        message = "What?",
        timestamp = "3:13 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 493,
        message = "A lazy Sunday where we don't do anything.",
        timestamp = "3:14 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 494,
        message = "Now that's my kind of plan.",
        timestamp = "3:15 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 495,
        message = "Exactly.",
        timestamp = "3:16 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 496,
        message = "No schedules, no rushing, no trying to make everything perfect.",
        timestamp = "3:17 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 497,
        message = "Just relaxing.",
        timestamp = "3:18 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 498,
        message = "I could get used to that.",
        timestamp = "3:19 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 499,
        message = "Me too.",
        timestamp = "3:20 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 500,
        message = "Then I guess we have another thing to add to the list.",
        timestamp = "3:21 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 501,
        message = "You know what I like about this?",
        timestamp = "3:22 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 502,
        message = "What?",
        timestamp = "3:23 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 503,
        message = "We don't have to plan everything immediately.",
        timestamp = "3:24 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 504,
        message = "We can just figure things out as we go.",
        timestamp = "3:25 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 505,
        message = "I actually prefer that.",
        timestamp = "3:26 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 506,
        message = "Good. Because I have absolutely no idea what next month looks like.",
        timestamp = "3:27 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 507,
        message = "Neither do I.",
        timestamp = "3:28 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 508,
        message = "Maybe that's part of the fun.",
        timestamp = "3:29 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 509,
        message = "Could be.",
        timestamp = "3:30 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 510,
        message = "What are you doing right now?",
        timestamp = "3:31 PM",
        type = MessageType.Received
    ),

    ChatMessage(
        id = 511,
        message = "Sitting on the balcony with a cup of coffee.",
        timestamp = "3:32 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 512,
        message = "That sounds peaceful.",
        timestamp = "3:33 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 513,
        message = "It is. There's barely any noise outside.",
        timestamp = "3:34 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 514,
        message = "Send me a picture.",
        timestamp = "3:35 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 515,
        message = "You just want to see if my photography skills have improved.",
        timestamp = "3:36 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 516,
        message = "Maybe.",
        timestamp = "3:37 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 517,
        message = "Fine. Give me a minute.",
        timestamp = "3:38 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 518,
        message = "I'm waiting.",
        timestamp = "3:39 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 519,
        message = "Okay, sent.",
        timestamp = "3:41 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 520,
        message = "Okay, that's actually really nice.",
        timestamp = "3:42 PM",
        type = MessageType.Received
    ),

    ChatMessage(
        id = 521,
        message = "Really?",
        timestamp = "3:43 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 522,
        message = "Yes. The lighting is really good.",
        timestamp = "3:44 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 523,
        message = "I didn't even notice that.",
        timestamp = "3:45 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 524,
        message = "That's probably why it works.",
        timestamp = "3:46 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 525,
        message = "I'll take that as a compliment.",
        timestamp = "3:47 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 526,
        message = "You should.",
        timestamp = "3:48 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 527,
        message = "I might actually start taking photography more seriously.",
        timestamp = "3:49 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 528,
        message = "You should. You clearly enjoy it.",
        timestamp = "3:50 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 529,
        message = "I do.",
        timestamp = "3:51 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 530,
        message = "Then keep doing it.",
        timestamp = "3:52 PM",
        type = MessageType.Received
    ),

    ChatMessage(
        id = 531,
        message = "Maybe I'll take some pictures when we go to the park.",
        timestamp = "3:53 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 532,
        message = "The kids would love that.",
        timestamp = "3:54 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 533,
        message = "I'll bring an extra camera battery just in case.",
        timestamp = "3:55 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 534,
        message = "You're already planning the photography session 😂",
        timestamp = "3:56 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 535,
        message = "I'm prepared.",
        timestamp = "3:57 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 536,
        message = "Apparently.",
        timestamp = "3:58 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 537,
        message = "What kind of camera do you use?",
        timestamp = "3:59 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 538,
        message = "Just a small one I've had for a while.",
        timestamp = "4:00 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 539,
        message = "Does it take good pictures?",
        timestamp = "4:01 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 540,
        message = "It does when I remember to actually use it.",
        timestamp = "4:02 PM",
        type = MessageType.Received
    ),

    ChatMessage(
        id = 541,
        message = "That's the hardest part.",
        timestamp = "4:03 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 542,
        message = "Exactly.",
        timestamp = "4:04 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 543,
        message = "You should send me some of your favorite photos sometime.",
        timestamp = "4:05 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 544,
        message = "I have quite a few.",
        timestamp = "4:06 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 545,
        message = "Then I'll need to see them.",
        timestamp = "4:07 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 546,
        message = "I'll make a small album.",
        timestamp = "4:08 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 547,
        message = "That sounds nice.",
        timestamp = "4:09 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 548,
        message = "Maybe I'll include the pictures from yesterday too.",
        timestamp = "4:10 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 549,
        message = "Definitely include those.",
        timestamp = "4:11 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 550,
        message = "Okay, I'll put them together tonight.",
        timestamp = "4:12 PM",
        type = MessageType.Received
    ),

    ChatMessage(
        id = 551,
        message = "No rush.",
        timestamp = "4:13 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 552,
        message = "I know.",
        timestamp = "4:14 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 553,
        message = "I actually enjoy putting albums together.",
        timestamp = "4:15 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 554,
        message = "Do you organize them by date or location?",
        timestamp = "4:16 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 555,
        message = "Usually by location, but sometimes I just group pictures that feel like they belong together.",
        timestamp = "4:17 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 556,
        message = "That makes more sense than organizing everything by date.",
        timestamp = "4:18 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 557,
        message = "Exactly. A date doesn't always tell you anything about the memory.",
        timestamp = "4:19 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 558,
        message = "That's actually a really good way to think about it.",
        timestamp = "4:20 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 559,
        message = "Pictures are supposed to remind you how something felt, not just when it happened.",
        timestamp = "4:21 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 560,
        message = "I like that.",
        timestamp = "4:22 PM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 561,
        message = "Maybe that's why I like photography so much.",
        timestamp = "4:23 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 562,
        message = "You should definitely keep doing it then.",
        timestamp = "4:24 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 563,
        message = "I will.",
        timestamp = "4:25 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 564,
        message = "And maybe you'll let me join you sometimes.",
        timestamp = "4:26 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 565,
        message = "I'd like that.",
        timestamp = "4:27 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 566,
        message = "Then it's another thing for our list.",
        timestamp = "4:28 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 567,
        message = "Our list is getting longer again.",
        timestamp = "4:29 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 568,
        message = "We're going to need a spreadsheet soon.",
        timestamp = "4:30 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 569,
        message = "Please don't make a spreadsheet 😂",
        timestamp = "4:31 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 570,
        message = "No promises.",
        timestamp = "4:32 PM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 571,
        message = "I have to go start dinner.",
        timestamp = "6:02 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 572,
        message = "What are you making tonight?",
        timestamp = "6:03 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 573,
        message = "Pasta.",
        timestamp = "6:04 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 574,
        message = "Simple and reliable.",
        timestamp = "6:05 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 575,
        message = "Exactly.",
        timestamp = "6:06 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 576,
        message = "Need any help?",
        timestamp = "6:07 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 577,
        message = "Unless you can magically cook from wherever you are, probably not.",
        timestamp = "6:08 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 578,
        message = "Unfortunately, that feature hasn't been invented yet.",
        timestamp = "6:09 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 579,
        message = "Someone needs to work on it.",
        timestamp = "6:10 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 580,
        message = "I'll add it to my list.",
        timestamp = "6:11 PM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 581,
        message = "Your list is becoming a problem.",
        timestamp = "6:12 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 582,
        message = "It's an organized problem.",
        timestamp = "6:13 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 583,
        message = "That doesn't make it better.",
        timestamp = "6:14 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 584,
        message = "I disagree.",
        timestamp = "6:15 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 585,
        message = "Of course you do.",
        timestamp = "6:16 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 586,
        message = "I'll let you cook before I get myself in trouble.",
        timestamp = "6:17 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 587,
        message = "Probably a wise decision.",
        timestamp = "6:18 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 588,
        message = "Talk later.",
        timestamp = "6:19 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 589,
        message = "Talk later ❤️",
        timestamp = "6:20 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 590,
        message = "Enjoy dinner.",
        timestamp = "6:21 PM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 591,
        message = "Dinner is done.",
        timestamp = "7:42 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 592,
        message = "How did it turn out?",
        timestamp = "7:43 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 593,
        message = "Pretty good actually.",
        timestamp = "7:44 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 594,
        message = "Only pretty good?",
        timestamp = "7:45 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 595,
        message = "I'm trying not to brag.",
        timestamp = "7:46 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 596,
        message = "You can brag a little.",
        timestamp = "7:47 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 597,
        message = "Fine. It was excellent.",
        timestamp = "7:48 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 598,
        message = "There we go.",
        timestamp = "7:49 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 599,
        message = "The kids even asked for seconds.",
        timestamp = "7:50 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 600,
        message = "Then I officially approve.",
        timestamp = "7:51 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 601,
        message = "So, what are you doing tonight?",
        timestamp = "8:02 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 602,
        message = "Probably watching something and relaxing.",
        timestamp = "8:03 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 603,
        message = "What are you thinking of watching?",
        timestamp = "8:04 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 604,
        message = "I haven't decided yet.",
        timestamp = "8:05 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 605,
        message = "We should watch something together sometime.",
        timestamp = "8:06 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 606,
        message = "I'd like that.",
        timestamp = "8:07 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 607,
        message = "But you're probably going to complain about my movie choices.",
        timestamp = "8:08 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 608,
        message = "I would never do that.",
        timestamp = "8:09 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 609,
        message = "You absolutely would.",
        timestamp = "8:10 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 610,
        message = "Okay, maybe a little.",
        timestamp = "8:11 PM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 611,
        message = "What's the worst movie you've ever watched?",
        timestamp = "8:12 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 612,
        message = "That's a dangerous question.",
        timestamp = "8:13 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 613,
        message = "Why?",
        timestamp = "8:14 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 614,
        message = "Because I have several candidates.",
        timestamp = "8:15 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 615,
        message = "Now I definitely want to hear them.",
        timestamp = "8:16 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 616,
        message = "I'll make you a list.",
        timestamp = "8:17 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 617,
        message = "Another list?",
        timestamp = "8:18 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 618,
        message = "I have a system.",
        timestamp = "8:19 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 619,
        message = "I'm starting to worry about this system.",
        timestamp = "8:20 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 620,
        message = "You shouldn't.",
        timestamp = "8:21 PM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 621,
        message = "That's exactly what someone with a questionable system would say.",
        timestamp = "8:22 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 622,
        message = "Okay, fair.",
        timestamp = "8:23 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 623,
        message = "What kind of movies do you actually like?",
        timestamp = "8:24 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 624,
        message = "I like movies that make me think about them afterward.",
        timestamp = "8:25 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 625,
        message = "So psychological movies?",
        timestamp = "8:26 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 626,
        message = "Sometimes. I also like good comedies and movies with really beautiful cinematography.",
        timestamp = "8:27 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 627,
        message = "That last part makes sense considering your photography interest.",
        timestamp = "8:28 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 628,
        message = "Maybe I just like pretty things.",
        timestamp = "8:29 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 629,
        message = "Nothing wrong with that.",
        timestamp = "8:30 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 630,
        message = "Good.",
        timestamp = "8:31 PM",
        type = MessageType.Received
    ),

    ChatMessage(
        id = 631,
        message = "Do you like going to the cinema?",
        timestamp = "8:32 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 632,
        message = "I do, but I don't go very often anymore.",
        timestamp = "8:33 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 633,
        message = "Why not?",
        timestamp = "8:34 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 634,
        message = "Life gets busy. Sometimes it's easier to watch something at home after everyone is asleep.",
        timestamp = "8:35 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 635,
        message = "That makes sense.",
        timestamp = "8:36 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 636,
        message = "But I do miss going to the cinema.",
        timestamp = "8:37 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 637,
        message = "Then maybe we should go sometime.",
        timestamp = "8:38 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 638,
        message = "Maybe we should.",
        timestamp = "8:39 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 639,
        message = "Another item for the list.",
        timestamp = "8:40 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 640,
        message = "Your list is getting out of control.",
        timestamp = "8:41 PM",
        type = MessageType.Received
    ),

    ChatMessage(
        id = 641,
        message = "I'm going to need a bigger notebook.",
        timestamp = "8:42 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 642,
        message = "Or a spreadsheet.",
        timestamp = "8:43 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 643,
        message = "I knew you'd come around.",
        timestamp = "8:44 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 644,
        message = "Don't get too excited.",
        timestamp = "8:45 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 645,
        message = "Too late.",
        timestamp = "8:46 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 646,
        message = "What else is on this mysterious list?",
        timestamp = "8:47 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 647,
        message = "Coffee, the park, photography, the ocean, dinner, dessert, movies, and apparently a spreadsheet.",
        timestamp = "8:48 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 648,
        message = "That's already quite a list.",
        timestamp = "8:49 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 649,
        message = "We haven't even started properly.",
        timestamp = "8:50 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 650,
        message = "That's true.",
        timestamp = "8:51 PM",
        type = MessageType.Received
    ),

    ChatMessage(
        id = 651,
        message = "What would you add?",
        timestamp = "8:52 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 652,
        message = "A quiet breakfast somewhere.",
        timestamp = "8:53 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 653,
        message = "That's a good one.",
        timestamp = "8:54 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 654,
        message = "And maybe a long drive with no particular destination.",
        timestamp = "8:55 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 655,
        message = "I really like that idea.",
        timestamp = "8:56 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 656,
        message = "Sometimes the best days are the ones you don't plan.",
        timestamp = "8:57 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 657,
        message = "That's becoming a theme with us.",
        timestamp = "8:58 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 658,
        message = "Maybe that's not such a bad theme.",
        timestamp = "8:59 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 659,
        message = "I don't think it is.",
        timestamp = "9:00 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 660,
        message = "Neither do I.",
        timestamp = "9:01 PM",
        type = MessageType.Received
    ),

    ChatMessage(
        id = 661,
        message = "Are the kids asleep yet?",
        timestamp = "9:12 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 662,
        message = "The younger one is. The older one is still reading.",
        timestamp = "9:13 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 663,
        message = "What is she reading?",
        timestamp = "9:14 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 664,
        message = "A mystery novel. She's completely obsessed with it.",
        timestamp = "9:15 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 665,
        message = "I remember being like that with books.",
        timestamp = "9:16 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 666,
        message = "Were you the kind of person who stayed up late reading?",
        timestamp = "9:17 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 667,
        message = "Absolutely. I'd tell myself I'd read one more chapter and then suddenly it would be two in the morning.",
        timestamp = "9:18 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 668,
        message = "That sounds familiar.",
        timestamp = "9:19 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 669,
        message = "So you're a reader too?",
        timestamp = "9:20 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 670,
        message = "When I have the time.",
        timestamp = "9:21 PM",
        type = MessageType.Received
    ),

    ChatMessage(
        id = 671,
        message = "What kind of books?",
        timestamp = "9:22 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 672,
        message = "Mostly fiction. Sometimes biographies or anything that teaches me something new.",
        timestamp = "9:23 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 673,
        message = "That's a good combination.",
        timestamp = "9:24 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 674,
        message = "What about you?",
        timestamp = "9:25 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 675,
        message = "I go through phases. I'll read five books in a month and then won't touch one for three months.",
        timestamp = "9:26 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 676,
        message = "That's still better than never reading.",
        timestamp = "9:27 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 677,
        message = "True.",
        timestamp = "9:28 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 678,
        message = "Maybe we should exchange book recommendations.",
        timestamp = "9:29 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 679,
        message = "I'd like that.",
        timestamp = "9:30 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 680,
        message = "Okay, that's officially going on the list.",
        timestamp = "9:31 PM",
        type = MessageType.Received
    ),

    ChatMessage(
        id = 681,
        message = "I'm starting to think you just enjoy adding things to that list.",
        timestamp = "9:32 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 682,
        message = "Maybe I do.",
        timestamp = "9:33 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 683,
        message = "At least you're consistent.",
        timestamp = "9:34 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 684,
        message = "Consistency is important.",
        timestamp = "9:35 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 685,
        message = "You really have an answer for everything.",
        timestamp = "9:36 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 686,
        message = "Not everything.",
        timestamp = "9:37 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 687,
        message = "Like what?",
        timestamp = "9:38 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 688,
        message = "I'm still trying to figure out what my favorite part of yesterday was.",
        timestamp = "9:39 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 689,
        message = "What do you think it was?",
        timestamp = "9:40 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 690,
        message = "Probably seeing everyone get along so naturally.",
        timestamp = "9:41 PM",
        type = MessageType.Received
    ),

    ChatMessage(
        id = 691,
        message = "Mine was probably the kids showing me their drawings.",
        timestamp = "9:42 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 692,
        message = "I knew you'd say that.",
        timestamp = "9:43 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 693,
        message = "They were genuinely excited.",
        timestamp = "9:44 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 694,
        message = "They were.",
        timestamp = "9:45 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 695,
        message = "I'm glad they trusted me enough to share something they cared about.",
        timestamp = "9:46 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 696,
        message = "That meant more to me than you probably realize.",
        timestamp = "9:47 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 697,
        message = "I'm glad.",
        timestamp = "9:48 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 698,
        message = "I think this is going to be okay.",
        timestamp = "9:49 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 699,
        message = "I think so too.",
        timestamp = "9:50 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 700,
        message = "Good night ❤️",
        timestamp = "9:51 PM",
        type = MessageType.Received
    ),

    ChatMessage(
        id = 701,
        message = "Good night.",
        timestamp = "9:52 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 702,
        message = "Sleep well.",
        timestamp = "9:53 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 703,
        message = "You too.",
        timestamp = "9:54 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 704,
        message = "Talk tomorrow?",
        timestamp = "9:55 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 705,
        message = "Definitely.",
        timestamp = "9:56 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 706,
        message = "Okay then.",
        timestamp = "9:57 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 707,
        message = "Goodnight 😊",
        timestamp = "9:58 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 708,
        message = "Goodnight.",
        timestamp = "9:59 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 709,
        message = "And don't forget the spreadsheet.",
        timestamp = "10:00 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 710,
        message = "I knew you were going to say that 😂",
        timestamp = "10:01 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 711,
        message = "Morning.",
        timestamp = "8:04 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 712,
        message = "Morning. Did you actually make the spreadsheet?",
        timestamp = "8:05 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 713,
        message = "I was hoping you had forgotten about that.",
        timestamp = "8:06 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 714,
        message = "Absolutely not.",
        timestamp = "8:07 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 715,
        message = "Fine. I'll make one.",
        timestamp = "8:08 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 716,
        message = "Make sure you add a priority column.",
        timestamp = "8:09 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 717,
        message = "Priority?",
        timestamp = "8:10 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 718,
        message = "Obviously. Some things are more important than others.",
        timestamp = "8:11 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 719,
        message = "Okay, what's the highest priority?",
        timestamp = "8:12 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 720,
        message = "Dessert.",
        timestamp = "8:13 AM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 721,
        message = "I should have known.",
        timestamp = "8:14 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 722,
        message = "Some things are simply non-negotiable.",
        timestamp = "8:15 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 723,
        message = "Fine. Dessert gets priority one.",
        timestamp = "8:16 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 724,
        message = "Coffee gets priority two.",
        timestamp = "8:17 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 725,
        message = "And the park?",
        timestamp = "8:18 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 726,
        message = "Priority three.",
        timestamp = "8:19 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 727,
        message = "That's reasonable.",
        timestamp = "8:20 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 728,
        message = "See? We make a great planning team.",
        timestamp = "8:21 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 729,
        message = "You mean you make lists and I approve them.",
        timestamp = "8:22 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 730,
        message = "Exactly.",
        timestamp = "8:23 AM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 731,
        message = "I'm going to pretend that's how it works.",
        timestamp = "8:24 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 732,
        message = "Good.",
        timestamp = "8:25 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 733,
        message = "What are you doing today?",
        timestamp = "8:26 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 734,
        message = "I have some work to finish, then I might go out for a while.",
        timestamp = "8:27 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 735,
        message = "Anywhere interesting?",
        timestamp = "8:28 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 736,
        message = "Not sure yet. Maybe I'll find somewhere with a nice view.",
        timestamp = "8:29 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 737,
        message = "Take your camera.",
        timestamp = "8:30 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 738,
        message = "You really want me to practice photography, don't you?",
        timestamp = "8:31 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 739,
        message = "I think you enjoy it more than you admit.",
        timestamp = "8:32 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 740,
        message = "Maybe you're right.",
        timestamp = "8:33 AM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 741,
        message = "Send me whatever you take.",
        timestamp = "10:02 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 742,
        message = "Even the bad ones?",
        timestamp = "10:03 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 743,
        message = "Especially the bad ones.",
        timestamp = "10:04 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 744,
        message = "Why?",
        timestamp = "10:05 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 745,
        message = "Because eventually we'll be able to look back and see how much you've improved.",
        timestamp = "10:06 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 746,
        message = "That's actually a really nice way of looking at it.",
        timestamp = "10:07 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 747,
        message = "Keep the first ones somewhere safe.",
        timestamp = "10:08 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 748,
        message = "So I can embarrass myself later?",
        timestamp = "10:09 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 749,
        message = "Exactly 😂",
        timestamp = "10:10 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 750,
        message = "Deal.",
        timestamp = "10:11 AM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 751,
        message = "I have another question.",
        timestamp = "11:40 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 752,
        message = "You have a lot of questions today.",
        timestamp = "11:41 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 753,
        message = "I'm curious.",
        timestamp = "11:42 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 754,
        message = "Go ahead.",
        timestamp = "11:43 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 755,
        message = "What's one place you've always wanted to visit but never had the chance to?",
        timestamp = "11:44 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 756,
        message = "There are actually quite a few.",
        timestamp = "11:45 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 757,
        message = "Tell me one.",
        timestamp = "11:46 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 758,
        message = "Somewhere with huge mountains, clear skies, and almost no city lights.",
        timestamp = "11:47 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 759,
        message = "That sounds beautiful.",
        timestamp = "11:48 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 760,
        message = "I'd probably spend the entire night taking pictures.",
        timestamp = "11:49 AM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 761,
        message = "And I'd probably spend the entire night telling you to stop taking pictures and enjoy the view.",
        timestamp = "11:50 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 762,
        message = "That's fair.",
        timestamp = "11:51 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 763,
        message = "Sometimes you need someone to remind you to put the camera down.",
        timestamp = "11:52 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 764,
        message = "I'll remember that.",
        timestamp = "11:53 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 765,
        message = "Good.",
        timestamp = "11:54 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 766,
        message = "What about you? Where would you go?",
        timestamp = "11:55 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 767,
        message = "Somewhere near the sea, preferably somewhere quiet where I can just sit and listen to the waves.",
        timestamp = "11:56 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 768,
        message = "You really like quiet places.",
        timestamp = "11:57 AM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 769,
        message = "I think I appreciate them more now.",
        timestamp = "11:58 AM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 770,
        message = "Maybe we should find one together someday.",
        timestamp = "11:59 AM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 771,
        message = "I'd like that.",
        timestamp = "12:00 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 772,
        message = "No spreadsheet required.",
        timestamp = "12:01 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 773,
        message = "Are you sure?",
        timestamp = "12:02 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 774,
        message = "Absolutely.",
        timestamp = "12:03 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 775,
        message = "Then I'll believe you.",
        timestamp = "12:04 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 776,
        message = "You should.",
        timestamp = "12:05 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 777,
        message = "I do.",
        timestamp = "12:06 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 778,
        message = "I'm starting to think we could actually make some of these plans happen.",
        timestamp = "12:07 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 779,
        message = "I think we already have.",
        timestamp = "12:08 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 780,
        message = "That's true.",
        timestamp = "12:09 PM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 781,
        message = "Coffee happened.",
        timestamp = "12:10 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 782,
        message = "Dinner happened.",
        timestamp = "12:11 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 783,
        message = "The park is next.",
        timestamp = "12:12 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 784,
        message = "And then the ocean.",
        timestamp = "12:13 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 785,
        message = "One step at a time.",
        timestamp = "12:14 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 786,
        message = "Agreed.",
        timestamp = "12:15 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 787,
        message = "I have to go for a little while.",
        timestamp = "1:22 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 788,
        message = "Everything okay?",
        timestamp = "1:23 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 789,
        message = "Yeah, just some things I need to take care of.",
        timestamp = "1:24 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 790,
        message = "Okay. Take your time.",
        timestamp = "1:25 PM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 791,
        message = "I'll message you later.",
        timestamp = "1:26 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 792,
        message = "I'll be here.",
        timestamp = "1:27 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 793,
        message = "That's nice to know.",
        timestamp = "1:28 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 794,
        message = "Anytime.",
        timestamp = "1:29 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 795,
        message = "Talk soon.",
        timestamp = "1:30 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 796,
        message = "Talk soon.",
        timestamp = "1:31 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 797,
        message = "I'm back.",
        timestamp = "3:45 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 798,
        message = "That was quicker than expected.",
        timestamp = "3:46 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 799,
        message = "I told you I wouldn't be gone long.",
        timestamp = "3:47 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 800,
        message = "Welcome back.",
        timestamp = "3:48 PM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 801,
        message = "Did you finish your work?",
        timestamp = "3:49 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 802,
        message = "Almost. Just one more thing.",
        timestamp = "3:50 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 803,
        message = "I'll let you finish.",
        timestamp = "3:51 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 804,
        message = "You're learning.",
        timestamp = "3:52 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 805,
        message = "Slowly.",
        timestamp = "3:53 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 806,
        message = "Very slowly.",
        timestamp = "3:54 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 807,
        message = "I'll take that as progress.",
        timestamp = "3:55 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 808,
        message = "You should.",
        timestamp = "3:56 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 809,
        message = "Okay, I'll stop distracting you.",
        timestamp = "3:57 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 810,
        message = "Thanks. I'll talk to you once I'm done.",
        timestamp = "3:58 PM",
        type = MessageType.Sent
    ),

    ChatMessage(
        id = 811,
        message = "Good luck.",
        timestamp = "3:59 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 812,
        message = "Thanks.",
        timestamp = "4:00 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 813,
        message = "How's it going?",
        timestamp = "4:36 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 814,
        message = "Done.",
        timestamp = "4:37 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 815,
        message = "Finally!",
        timestamp = "4:38 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 816,
        message = "Now I can relax.",
        timestamp = "4:39 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 817,
        message = "Good. You deserve it.",
        timestamp = "4:40 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 818,
        message = "So, what's next?",
        timestamp = "4:41 PM",
        type = MessageType.Sent
    ),
    ChatMessage(
        id = 819,
        message = "Coffee?",
        timestamp = "4:42 PM",
        type = MessageType.Received
    ),
    ChatMessage(
        id = 820,
        message = "Always.",
        timestamp = "4:43 PM",
        type = MessageType.Sent
    )
)