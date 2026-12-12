package com.travelbooking.model;
   import java.time.LocalDate;
   public class Review {
   private final String author; private final int score; private String comment; private final LocalDate date;
public Review(String author,int score,String comment,LocalDate date){if(author==null||author.isBlank()||score<1||score>5||comment==null||comment.isBlank()||date==null)throw new IllegalArgumentException("Invalid review");this.author=author;this.score=score;this.comment=comment;this.date=date;}
public void editComment(String c){if(c==null||c.isBlank())throw new IllegalArgumentException("Comment required");comment=c.trim();}
public boolean isPositive(){return score>=4;} public int getScore(){return score;}
public String getAuthor() {
    return author;
}

public String getComment() {
    return comment;
}

public LocalDate getDate() {
    return date;
}

   }
