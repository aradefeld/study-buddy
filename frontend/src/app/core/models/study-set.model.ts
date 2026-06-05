export interface TermRequest {
    question: string;
    answer: string;
    sortOrder?: number;
  }
  
  export interface TermResponse {
    id: number;
    question: string;
    answer: string;
    sortOrder: number;
  }
  
  export interface StudySetSummary {
    id: number;
    title: string;
    description: string | null;
    createdAt: string;
    updatedAt: string;
  }
  
  export interface StudySetDetail extends StudySetSummary {
    terms: TermResponse[];
  }